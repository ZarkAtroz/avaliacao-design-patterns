package ex2;

import java.util.HashMap;

/**
 * 1. O Sistema Legado (Adaptee).
 * Esta é a classe existente com a interface incompatível (métodos
 * complexos e tipos de dados obsoletos).
 */
public class SistemaBancarioLegado {

    // O método legado que esperamos adaptar
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("[LEGADO] Recebido para processamento: " + parametros);

        // Simula a validação dos parâmetros legados
        if (!parametros.containsKey("ID_TERMINAL") || !parametros.containsKey("codigo_moeda")) {
            throw new IllegalArgumentException("Parâmetros legados obrigatórios ausentes!");
        }

        // Simula o processamento...
        HashMap<String, Object> respostaLegada = new HashMap<>();
        respostaLegada.put("status_code", 200); // Resposta em formato legado
        respostaLegada.put("id_confirmacao", "LEGADO_XYZ-789");
        respostaLegada.put("data_proc", "2025-11-09");

        System.out.println("[LEGADO] Processamento concluído. Enviando resposta.");
        return respostaLegada;
    }
}