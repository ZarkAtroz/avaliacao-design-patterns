package ex3;

public class EstadoAlertaAmarelo implements EstadoUsina {
    private UsinaNuclear usina;

    public EstadoAlertaAmarelo(UsinaNuclear usina) { this.usina = usina; }

    @Override
    public void ligar() { System.out.println("Usina já está ligada (AMARELO)."); }

    @Override
    public void desligar() {
        System.out.println("Desligando usina sob alerta...");
        usina.setEstado(new EstadoDesligada(usina));
    }

    @Override
    public void verificarSensores() {
        System.out.println("Verificando sensores (AMARELO)...");

        // REGRA DE TRANSIÇÃO (AMARELO -> VERMELHO)
        // (A lógica de "30 segundos" seria mais complexa, aqui simplificamos)
        if (usina.getTemperatura() > 400) {
            System.out.println("ALERTA GRAVE: Temperatura > 400°C!");
            usina.setEstado(new EstadoAlertaVermelho(usina));
        }
        // REGRA DE TRANSIÇÃO (AMARELO -> NORMAL) - Bidirecional
        else if (usina.getTemperatura() <= 300) {
            System.out.println("INFO: Temperatura normalizada.");
            usina.setEstado(new EstadoOperacaoNormal(usina));
        }
    }

    @Override
    public void ativarManutencao() {
        System.out.println("ERRO: Não é possível entrar em manutenção com o reator ativo!");
    }

    @Override
    public void desativarManutencao() { System.out.println("Usina não está em manutenção."); }
}