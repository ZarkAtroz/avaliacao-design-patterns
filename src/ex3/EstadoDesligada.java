package ex3;

public class EstadoDesligada implements EstadoUsina {
    private UsinaNuclear usina;

    public EstadoDesligada(UsinaNuclear usina) { this.usina = usina; }

    @Override
    public void ligar() {
        System.out.println("Ligando reator... Iniciando OPERACAO_NORMAL.");
        usina.setEstado(new EstadoOperacaoNormal(usina));
    }

    @Override
    public void desligar() {
        System.out.println("Usina já está desligada.");
    }

    @Override
    public void verificarSensores() {
        System.out.println("Sensores inativos (Usina desligada).");
    }

    @Override
    public void ativarManutencao() {
        System.out.println("Entrando em modo de MANUTENCAO.");
        usina.setEstado(new EstadoManutencao(usina));
    }

    @Override
    public void desativarManutencao() {
        System.out.println("Usina está desligada, não em manutenção.");
    }
}