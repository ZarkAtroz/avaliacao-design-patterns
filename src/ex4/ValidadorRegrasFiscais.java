package ex4;

/**
 * Validador 3: Regras Fiscais (modifica, mas sem rollback real)
 */
public class ValidadorRegrasFiscais implements Validador {
    @Override
    public boolean executar(ValidationContext context) {
        System.out.println("3. Validando Regras Fiscais (Impostos)...");
        context.documento.setImpostosCalculados(true);

        // Simulação de falha (descomente para testar):
        // context.addError("Cálculo de ICMS inválido.", this);

        return true; // Modificou o estado (mas rollback não se aplica aqui)
    }

    @Override
    public void fazerRollback(ValidationContext context) {
        System.out.println("   -> Rollback Regras Fiscais (não aplicável)");
    }
}