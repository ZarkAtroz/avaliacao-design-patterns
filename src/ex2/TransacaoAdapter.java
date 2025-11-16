package ex2;

import java.util.HashMap;

/**
 * 3. O Adapter (TransacaoAdapter).
 *
 * DECISÃO DE DESIGN:
 * Esta classe implementa a interface moderna (Target) `ProcessadorTransacoes`
 * e, ao mesmo tempo, contém uma instância do sistema legado (Adaptee)
 * `SistemaBancarioLegado`.
 *
 * Ela é responsável por traduzir as chamadas em AMBAS as direções.
 */
public class TransacaoAdapter implements ProcessadorTransacoes {

    // O Adapter "envolve" (ou "contém") o sistema legado
    private final SistemaBancarioLegado legado;

    public TransacaoAdapter(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public RespostaTransacao autorizar(String cartao, double valor, String moeda) {

        // 1. TRADUÇÃO (Ida): Converte os parâmetros modernos para o HashMap legado
        HashMap<String, Object> parametrosLegado = new HashMap<>();
        parametrosLegado.put("numero_cartao", cartao);
        parametrosLegado.put("total_compra", valor);

        // 2. TRATAMENTO (Restrição de Moeda): Converte a string de moeda para o código
        parametrosLegado.put("codigo_moeda", converterMoedaParaCodigo(moeda));

        // 3. TRATAMENTO (Restrição de Campo Obrigatório): Adiciona o campo que
        // o legado exige, mas a interface moderna não fornece.
        parametrosLegado.put("ID_TERMINAL", "LOJA_ONLINE_01");

        System.out.println("[ADAPTER] Traduzindo chamada moderna para o legado...");

        // 4. DELEGAÇÃO: Chama o método real do sistema legado
        HashMap<String, Object> respostaLegada = legado.processarTransacao(parametrosLegado);

        System.out.println("[ADAPTER] Traduzindo resposta legada para moderna...");

        // 5. TRADUÇÃO (Volta): Converte a resposta (HashMap) do legado
        // para o objeto de resposta moderno (RespostaTransacao)
        return converterRespostaLegada(respostaLegada);
    }

    /**
     * Método auxiliar privado para a lógica de tradução de moeda.
     */
    private int converterMoedaParaCodigo(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default: return 0; // Código de moeda inválido/padrão
        }
    }

    /**
     * Método auxiliar privado para a lógica de tradução da resposta (Bidirecional).
     */
    private RespostaTransacao converterRespostaLegada(HashMap<String, Object> respostaLegada) {
        int statusCode = (int) respostaLegada.getOrDefault("status_code", 500);
        String idConfirmacao = (String) respostaLegada.getOrDefault("id_confirmacao", "ERRO_DESCONHECIDO");

        boolean autorizada = (statusCode == 200);

        return new RespostaTransacao(autorizada, idConfirmacao);
    }
}