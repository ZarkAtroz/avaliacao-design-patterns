package ex3;

public class EstadoAlertaVermelho implements EstadoUsina {
    private UsinaNuclear usina;

    public EstadoAlertaVermelho(UsinaNuclear usina) { this.usina = usina; }

    @Override
    public void ligar() { System.out.println("Usina já está ligada (VERMELHO)."); }

    @Override
    public void desligar() {
        System.out.println("Iniciando desligamento de emergência...");
        usina.setEstado(new EstadoDesligada(usina));
    }

    @Override
    public void verificarSensores() {
        System.out.println("Verificando sensores (VERMELHO)...");

        // REGRA DE TRANSIÇÃO (VERMELHO -> EMERGENCIA)
        // Esta é a única classe que pode fazer esta transição
        if (!usina.isSistemaResfriamentoOk()) {
            System.out.println("FALHA CRÍTICA: Sistema de resfriamento falhou!");
            usina.setEstado(new EstadoEmergencia(usina));
        }
        // REGRA DE TRANSIÇÃO (VERMELHO -> AMARELO) - Bidirecional
        else if (usina.getTemperatura() <= 400) {
            System.out.println("INFO: Temperatura baixou para nível AMARELO.");
            usina.setEstado(new EstadoAlertaAmarelo(usina));
        }
    }

    @Override
    public void ativarManutencao() {
        System.out.println("ERRO: Impossível entrar em manutenção em ALERTA VERMELHO!");
    }

    @Override
    public void desativarManutencao() { System.out.println("Usina não está em manutenção."); }
}