package ex2;

/**
 * 4. O Cliente (Demo).
 * Este código demonstra o uso. O cliente depende apenas da abstração
 * (Interface `ProcessadorTransacoes`), em conformidade com o
 * Princípio da Inversão de Dependência (SOLID).
 */
public class Main {

    public static void main(String[] args) {
        // 1. Instancia o sistema legado real
        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();

        // 2. "Envolve" o legado no Adapter e o armazena na interface moderna
        // O cliente NÃO conhece o 'sistemaLegado', apenas o 'processador'.
        ProcessadorTransacoes processador = new TransacaoAdapter(sistemaLegado);

        // 3. O cliente faz a chamada usando a interface moderna e simples
        System.out.println("CLIENTE: Solicitando autorização...");
        RespostaTransacao resposta = processador.autorizar("4444-5555-6666-7777", 250.99, "BRL");

        // 4. O cliente recebe uma resposta moderna e simples
        System.out.println("CLIENTE: Resposta recebida.");
        System.out.println(resposta);

        System.out.println("\n--- Outra Transação (EUR) ---");
        RespostaTransacao resposta2 = processador.autorizar("1111-2222-3333-4444", 80.00, "EUR");
        System.out.println(resposta2);
    }
}