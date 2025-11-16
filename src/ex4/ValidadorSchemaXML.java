package ex4;

/**
 * Validador 1: Schema XML (não modifica, sem rollback)
 */
public class ValidadorSchemaXML implements Validador {
    @Override
    public boolean executar(ValidationContext context) {
        System.out.println("1. Validando Schema XML...");

        // Simulação de falha (descomente para testar):
        // context.addError("XML fora do padrão XSD.", this);

        return false; // Não modificou o estado
    }

    @Override
    public void fazerRollback(ValidationContext context) {
        /* não aplicável */
    }
}