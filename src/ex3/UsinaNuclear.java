package ex3;

/**
 * 1. A Classe "Contexto" (UsinaNuclear).
 *
 * DECISÃO DE DESIGN (Padrão State):
 * A usina não sabe seu próprio estado. Ela apenas "tem" um estado.
 * Ela delega todas as ações (verificarSensores, desligar) para o
 * objeto de estado atual. Isso simplifica enormemente a classe Usina.
 *
 * Em conformidade com o Princípio Aberto/Fechado (OCP):
 * Se um novo estado for adicionado (ex: ALERTA_AZUL), esta classe
 * UsinaNuclear NÃO precisa ser modificada.
 */
public class UsinaNuclear {

    private EstadoUsina estadoAtual;

    // Dados físicos que os estados irão consultar
    private double temperatura = 25.0;
    private double pressao = 1.0;
    private boolean sistemaResfriamentoOk = true;

    public UsinaNuclear() {
        // O estado inicial é sempre DESLIGADA
        this.estadoAtual = new EstadoDesligada(this);
    }

    /**
     * DECISÃO DE DESIGN:
     * Este é o "setter" que permite aos objetos de estado
     * mudarem o estado da usina.
     */
    public void setEstado(EstadoUsina novoEstado) {
        System.out.println("-------------------------------------------------");
        System.out.println("MUDANÇA DE ESTADO: " + estadoAtual.getClass().getSimpleName() +
                " -> " + novoEstado.getClass().getSimpleName());
        System.out.println("-------------------------------------------------");
        this.estadoAtual = novoEstado;
    }

    // --- Métodos de delegação ---
    // A Usina delega o comportamento para o estado atual

    public void verificarSensores() {
        this.estadoAtual.verificarSensores();
    }

    public void ligar() {
        this.estadoAtual.ligar();
    }

    public void desligar() {
        this.estadoAtual.desligar();
    }

    public void ativarManutencao() {
        this.estadoAtual.ativarManutencao();
    }

    public void desativarManutencao() {
        this.estadoAtual.desativarManutencao();
    }

    // --- Getters e Setters para simulação ---
    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double t) {
        this.temperatura = t;
        System.out.println("SIMULAÇÃO: Temperatura ajustada para " + t + "°C");
    }

    public boolean isSistemaResfriamentoOk() { return sistemaResfriamentoOk; }
    public void setSistemaResfriamentoOk(boolean ok) {
        this.sistemaResfriamentoOk = ok;
        System.out.println("SIMULAÇÃO: Sistema de resfriamento falhou? " + !ok);
    }
}