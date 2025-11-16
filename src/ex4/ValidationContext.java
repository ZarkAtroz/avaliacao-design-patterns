package ex4;

import java.util.ArrayList;
import java.util.List;

/**
 * Contexto que é passado pela cadeia.
 * Carrega o documento e o ESTADO da validação (falhas, etc).
 */
public class ValidationContext {
    public final DocumentoFiscal documento;
    private final List<String> erros = new ArrayList<>();
    private int failureCount = 0;

    public ValidationContext(DocumentoFiscal doc) { this.documento = doc; }

    public void addError(String erro, Validador origem) {
        String msg = "[" + origem.getClass().getSimpleName() + "] " + erro;
        System.err.println(msg);
        erros.add(msg);
        failureCount++;
    }

    public int getFailureCount() { return failureCount; }
    public boolean hasErrors() { return failureCount > 0; }
    public boolean getErrosIniciaram() {
        // Regra: "se os anteriores [1 ou 2] falharem"
        // Se houver qualquer erro, os validadores 1 ou 2 já falharam.
        return hasErrors();
    }
    public List<String> getErros() { return erros; }
}