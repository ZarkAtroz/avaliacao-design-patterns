package ex3;

/**
 * DECISÃO DE DESIGN (Sobrescrita de Comportamento):
 * Este estado implementa a funcionalidade de "Manutenção".
 * Note como o método verificarSensores() tem um comportamento
 * completamente diferente, "sobrescrevendo" a lógica normal.
 */
public class EstadoManutencao implements EstadoUsina {
    private UsinaNuclear usina;

    public EstadoManutencao(UsinaNuclear usina) { this.usina = usina; }

    @Override
    public void ligar() {
        System.out.println("[MANUTENÇÃO] Impossível ligar o reator durante a manutenção.");
    }

    @Override
    public void desligar() {
        System.out.println("[MANUTENÇÃO] Usina já está desligada para manutenção.");
    }

    @Override
    public void verificarSensores() {
        System.out.println("[MANUTENÇÃO] Sensores em modo de diagnóstico. Ignorando alertas...");
    }

    @Override
    public void ativarManutencao() {
        System.out.println("[MANUTENÇÃO] Usina já está em manutenção.");
    }

    @Override
    public void desativarManutencao() {
        System.out.println("Saindo do modo de manutenção. Usina DESLIGADA.");
        usina.setEstado(new EstadoDesligada(usina));
    }
}