package ex4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

/**
 * DECISÃO DE DESIGN (Orquestrador do CoR):
 * Esta classe gerencia a cadeia. Ela é responsável por:
 * 1. Executar os validadores em ordem.
 * 2. Aplicar o "Circuit Breaker".
 * 3. Aplicar a "Validação Condicional" (skip).
 * 4. Orquestrar o "Rollback" (Padrão Command).
 */
public class CadeiaDeValidacao {

    private final List<Validador> validadores = new ArrayList<>();
    private final int CIRCUIT_BREAKER_LIMIT = 3;

    public void adicionarValidador(Validador v) {
        this.validadores.add(v);
    }

    public ValidationContext processar(DocumentoFiscal doc) {
        ValidationContext context = new ValidationContext(doc);

        // Pilha para o Padrão Command (Rollback)
        Stack<Validador> executadosComSucesso = new Stack<>();
        boolean rollbackNecessario = false;

        System.out.println("--- Iniciando processamento da Nota: " + doc.getNumeroNota() + " ---");

        try {
            for (Validador validador : validadores) {

                // 1. REGRA: CIRCUIT BREAKER
                if (context.getFailureCount() >= CIRCUIT_BREAKER_LIMIT) {
                    System.out.println("!!! CIRCUIT BREAKER ATIVADO !!! Mais de 3 falhas. Interrompendo cadeia.");
                    rollbackNecessario = true; // Se o circuit breaker ativou, algo falhou
                    break;
                }

                // 2. REGRA: VALIDAÇÃO CONDICIONAL (Restrição)
                // "validadores 3 e 5 devem ser executados apenas se os anteriores passarem"
                boolean éCondicional = (validador instanceof ValidadorRegrasFiscais) || (validador instanceof ValidadorSefaz);
                if (éCondicional && context.getErrosIniciaram()) {
                    System.out.println("... Pulando " + validador.getClass().getSimpleName() + " (falha anterior).");
                    continue;
                }

                // 3. EXECUÇÃO (com simulação de Timeout)
                // (O timeout real seria feito com ExecutorService, aqui apenas simulamos)
                boolean modificou = validador.executar(context);

                // Se executou e modificou estado, adiciona à pilha de rollback
                if (modificou) {
                    executadosComSucesso.push(validador);
                }

                // 4. REGRA: ROLLBACK (Constraint)
                // "validador 4 deve fazer rollback da inserção se validações subsequentes falharem"
                // Verificamos se a SEFAZ (Validador 5) falhou
                if (validador instanceof ValidadorSefaz && context.hasErrors()) {
                    rollbackNecessario = true;
                    System.out.println("!!! Falha na SEFAZ detectada. Acionando rollback...");
                    break; // Interrompe a cadeia
                }
            }
        } catch (Exception e) {
            // Captura de Timeouts, etc.
            context.addError("Erro inesperado na cadeia: " + e.getMessage(), null);
            rollbackNecessario = true;
        }

        // 5. PROCESSAMENTO DO ROLLBACK
        if (rollbackNecessario) {
            System.out.println("--- Iniciando Rollback ---");
            while (!executadosComSucesso.isEmpty()) {
                Validador v = executadosComSucesso.pop();
                v.fazerRollback(context);
            }
        }

        System.out.println("--- Processamento Concluído. Falhas: " + context.getFailureCount() + " ---");
        return context;
    }
}