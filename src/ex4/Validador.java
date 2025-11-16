package ex4;

/**
 * DECISÃO DE DESIGN (Command + CoR):
 * Esta interface define o contrato para todos os validadores (handlers).
 * - executar(): Processa a validação.
 * - fazerRollback(): Desfaz a operação (Padrão Command).
 */
public interface Validador {
    // Retorna 'true' se a execução modificou o estado (precisa de rollback)
    boolean executar(ValidationContext context);

    // Desfaz o que 'executar' fez
    void fazerRollback(ValidationContext context);
}