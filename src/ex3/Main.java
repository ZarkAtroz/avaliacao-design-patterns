package ex3;

public class Main {
    public static void main(String[] args) {
        UsinaNuclear usina = new UsinaNuclear();

        // 1. Simula ativação de manutenção
        usina.ativarManutencao(); // OK (DESLIGADA -> MANUTENCAO)
        usina.verificarSensores(); // Comportamento sobrescrito
        usina.desativarManutencao(); // OK (MANUTENCAO -> DESLIGADA)

        // 2. Simula ligar a usina
        usina.ligar(); // OK (DESLIGADA -> NORMAL)
        usina.verificarSensores();

        // 3. Simula Alerta Amarelo
        usina.setTemperatura(350);
        usina.verificarSensores(); // OK (NORMAL -> AMARELO)

        // 4. Simula Alerta Vermelho
        usina.setTemperatura(450);
        usina.verificarSensores(); // OK (AMARELO -> VERMELHO)

        // 5. Simula retorno ao Amarelo (Bidirecional)
        usina.setTemperatura(380);
        usina.verificarSensores(); // OK (VERMELHO -> AMARELO)

        // 6. Simula retorno ao Normal (Bidirecional)
        usina.setTemperatura(290);
        usina.verificarSensores(); // OK (AMARELO -> NORMAL)

        // 7. Simula a transição para Emergência (único caminho)
        System.out.println("\n--- SIMULANDO EMERGÊNCIA ---");
        usina.setTemperatura(350);
        usina.verificarSensores(); // NORMAL -> AMARELO
        usina.setTemperatura(450);
        usina.verificarSensores(); // AMARELO -> VERMELHO

        // Regra: EMERGENCIA só vem de VERMELHO
        usina.setSistemaResfriamentoOk(false);
        usina.verificarSensores(); // OK (VERMELHO -> EMERGENCIA)

        // 8. Simula estado terminal
        usina.desligar(); // Não faz nada
        usina.setTemperatura(20); // Tenta esfriar
        usina.verificarSensores(); // Não adianta
    }
}