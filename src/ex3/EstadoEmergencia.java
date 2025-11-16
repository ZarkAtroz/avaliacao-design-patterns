package ex3;

/**
 * DECISÃO DE DESIGN (Estado Terminal):
 * Este estado impede transições circulares perigosas.
 * Uma vez em EMERGENCIA, o sistema trava e não pode ser
 * alterado programaticamente, exigindo intervenção manual
 * (que seria um "new UsinaNuclear()" no mundo real).
 */
public class EstadoEmergencia implements EstadoUsina {
    private UsinaNuclear usina;

    public EstadoEmergencia(UsinaNuclear usina) { this.usina = usina; }

    @Override
    public void ligar() {
        System.out.println("TRAVADO: Estado de EMERGÊNCIA. Operação impossível.");
    }

    @Override
    public void desligar() {
        System.out.println("TRAVADO: Estado de EMERGÊNCIA. Desligamento automático em curso.");
    }

    @Override
    public void verificarSensores() {
        System.out.println("TRAVADO: Estado de EMERGÊNCIA. Meltdown iminente.");
    }

    @Override
    public void ativarManutencao() {
        System.out.println("TRAVADO: Estado de EMERGÊNCIA. Operação impossível.");
    }

    @Override
    public void desativarManutencao() {
        System.out.println("TRAVADO: Estado de EMERGÊNCIA. Operação impossível.");
    }
}