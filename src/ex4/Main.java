package ex4;

public class Main {
    public static void main(String[] args) {

        // --- CENÁRIO 1: Falha na SEFAZ (Validador 5) e Rollback do DB (Validador 4) ---
        // Aqui, os validadores 1, 2, 3, 4 são "dummy" e vão falhar
        // para simular o cenário de rollback da SEFAZ.
        // Vamos criar validadores "Mock" que falham nos lugares certos.

        CadeiaDeValidacao cadeiaRollback = new CadeiaDeValidacao();
        cadeiaRollback.adicionarValidador(new ValidadorSchemaXML()); // 1. Passa
        cadeiaRollback.adicionarValidador(new ValidadorCertificado()); // 2. Passa
        cadeiaRollback.adicionarValidador(new ValidadorRegrasFiscais()); // 3. Passa
        cadeiaRollback.adicionarValidador(new ValidadorDatabase()); // 4. Passa (e insere)
        cadeiaRollback.adicionarValidador(new ValidadorSefaz()); // 5. FALHA!

        DocumentoFiscal nota1 = new DocumentoFiscal("<xml>...</xml>", "NF-100");
        cadeiaRollback.processar(nota1);


        // --- CENÁRIO 2: Falha Condicional (Validador 1 falha, 3 e 5 pulam) ---
        CadeiaDeValidacao cadeiaCondicional = new CadeiaDeValidacao();

        // Mock do Validador 1 para falhar
        Validador xmlComFalha = new ValidadorSchemaXML() {
            @Override public boolean executar(ValidationContext context) {
                super.executar(context);
                context.addError("XML fora do padrão XSD.", this);
                return false;
            }
        };

        cadeiaCondicional.adicionarValidador(xmlComFalha); // 1. FALHA!
        cadeiaCondicional.adicionarValidador(new ValidadorCertificado()); // 2. Roda
        cadeiaCondicional.adicionarValidador(new ValidadorRegrasFiscais()); // 3. PULA!
        cadeiaCondicional.adicionarValidador(new ValidadorDatabase()); // 4. Roda
        cadeiaCondicional.adicionarValidador(new ValidadorSefaz()); // 5. PULA!

        DocumentoFiscal nota2 = new DocumentoFiscal("<xml>...</xml>", "NF-200");
        cadeiaCondicional.processar(nota2);


        // --- CENÁRIO 3: Circuit Breaker (3 falhas) ---
        CadeiaDeValidacao cadeiaCircuitBreaker = new CadeiaDeValidacao();

        Validador dbComFalha = new ValidadorDatabase() {
            @Override public boolean executar(ValidationContext context) {
                super.executar(context);
                context.addError("Nota já existe.", this);
                return true;
            }
        };

        cadeiaCircuitBreaker.adicionarValidador(xmlComFalha); // 1. FALHA 1
        cadeiaCircuitBreaker.adicionarValidador(xmlComFalha); // 2. FALHA 2 (reusando)
        cadeiaCircuitBreaker.adicionarValidador(dbComFalha);  // 3. FALHA 3
        cadeiaCircuitBreaker.adicionarValidador(new ValidadorSefaz()); // 4. NÃO DEVE RODAR

        DocumentoFiscal nota3 = new DocumentoFiscal("<xml>...</xml>", "NF-300");
        cadeiaCircuitBreaker.processar(nota3);
    }
}
