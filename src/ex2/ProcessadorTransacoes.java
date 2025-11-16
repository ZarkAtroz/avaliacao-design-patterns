package ex2;

/**
 * 2b. A Interface Moderna (Target).
 * Esta é a interface que o nosso código cliente usará.
 */
public interface ProcessadorTransacoes {
    RespostaTransacao autorizar(String cartao, double valor, String moeda);
}
