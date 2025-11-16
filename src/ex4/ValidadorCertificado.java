package ex4;

/**
 * Validador 2: Certificado Digital (não modifica, sem rollback)
 */
public class ValidadorCertificado implements Validador {
    @Override
    public boolean executar(ValidationContext context) {
        System.out.println("2. Validando Certificado Digital...");

        // Simulação de timeout (50ms)
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {}

        return false;
    }

    @Override
    public void fazerRollback(ValidationContext context) {
        /* não aplicável */
    }
}
