package ex2;

/**
 * 2a. DTO de Resposta Moderno.
 * Um objeto simples para a resposta que o cliente espera.
 */
public class RespostaTransacao {
    private final boolean autorizada;
    private final String idConfirmacao;

    public RespostaTransacao(boolean autorizada, String idConfirmacao) {
        this.autorizada = autorizada;
        this.idConfirmacao = idConfirmacao;
    }

    @Override
    public String toString() {
        return "RespostaTransacao{" +
                "autorizada=" + autorizada +
                ", idConfirmacao='" + idConfirmacao + '\'' +
                '}';
    }
}