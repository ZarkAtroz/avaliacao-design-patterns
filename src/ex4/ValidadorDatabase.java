package ex4;

/**
 * Validador 4: Banco de Dados (MODIFICA e precisa de ROLLBACK)
 */
public class ValidadorDatabase implements Validador {
    private boolean inseriu = false;

    @Override
    public boolean executar(ValidationContext context) {
        System.out.println("4. Validando Duplicidade em Banco de Dados...");

        // Simulação: insere o número da nota para "reservar"
        System.out.println("   -> Inserindo lock no DB para: " + context.documento.getNumeroNota());
        this.inseriu = true;

        // Simulação de falha (descomente para testar no Cenário 3):
        // context.addError("Nota " + context.documento.getNumeroNota() + " já existe.", this);

        return true; // Modificou o estado!
    }

    @Override
    public void fazerRollback(ValidationContext context) {
        if (this.inseriu) {
            System.out.println("   -> ROLLBACK DB: Deletando lock do DB para: " + context.documento.getNumeroNota());
            this.inseriu = false;
        }
    }
}
