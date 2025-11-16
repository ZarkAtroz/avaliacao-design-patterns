package ex4;

// DTO simples para o documento
public class DocumentoFiscal {
    private String xmlConteudo;
    private boolean impostosCalculados = false;
    private String numeroNota;

    public DocumentoFiscal(String xml, String numero) {
        this.xmlConteudo = xml;
        this.numeroNota = numero;
    }

    public String getNumeroNota() { return numeroNota; }
    public void setImpostosCalculados(boolean v) { this.impostosCalculados = v; }
    public boolean impostosEstaoCalculados() { return impostosCalculados; }
}