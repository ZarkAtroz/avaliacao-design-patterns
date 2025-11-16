package ex3;

/**
 * 2. A Interface "State".
 * Define um contrato para todos os estados concretos.
 *
 * Em conformidade com o Princípio de Liskov (LSP):
 * A UsinaNuclear pode tratar qualquer implementação desta interface
 * da mesma forma, sem saber qual é a classe concreta.
 */
public interface EstadoUsina {
    void ligar();
    void desligar();
    void verificarSensores();
    void ativarManutencao();
    void desativarManutencao();
}