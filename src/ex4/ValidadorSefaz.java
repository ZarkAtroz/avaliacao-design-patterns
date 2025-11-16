package ex4;

/**
 * Validador 5: SEFAZ (não modifica, sem rollback)
 */
public class ValidadorSefaz implements Validador {
    @Override
    public boolean executar(ValidationContext context) {
        System.out.println("5. Consultando Serviço da SEFAZ...");

        // Simulação de timeout (consulta online)
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {}

        // Simulação de falha que FORÇA O ROLLBACK (Cenário 1)
        context.addError("SEFAZ offline ou recusou a nota.", this);

        return false;
    }

    @Override
    public void fazerRollback(ValidationContext context) {
        /* não aplicável */
    }
}
