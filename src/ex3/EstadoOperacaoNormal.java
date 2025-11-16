package ex3;

public class EstadoOperacaoNormal implements EstadoUsina {
    private UsinaNuclear usina;

    public EstadoOperacaoNormal(UsinaNuclear usina) { this.usina = usina; }

    @Override
    public void ligar() {
        System.out.println("Usina já está em operação normal.");
    }

    @Override
    public void desligar() {
        System.out.println("Desligando usina...");
        usina.setEstado(new EstadoDesligada(usina));
    }

    @Override
    public void verificarSensores() {
        System.out.println("Verificando sensores (NORMAL)...");
        // REGRA DE TRANSIÇÃO (NORMAL -> AMARELO)
        if (usina.getTemperatura() > 300) {
            System.out.println("ALERTA: Temperatura > 300°C!");
            usina.setEstado(new EstadoAlertaAmarelo(usina));
        }
    }

    @Override
    public void ativarManutencao() {
        System.out.println("ERRO: Não é possível entrar em manutenção com o reator ativo!");
    }

    @Override
    public void desativarManutencao() {
        System.out.println("Usina não está em manutenção.");
    }
}