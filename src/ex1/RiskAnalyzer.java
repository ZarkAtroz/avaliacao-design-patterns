package ex1;

/**
 * 4. O Contexto (O Analisador que USA a Strategy):
 * Esta classe mantém uma referência à interface Strategy (abstração).
 * Ela não conhece (e não precisa conhecer) a implementação concreta.
 * Ela também armazena o contexto de dados financeiros.
 */
public class RiskAnalyzer {

    private RiskStrategy currentStrategy;

    private FinancialContext financialContext;

    public RiskAnalyzer(FinancialContext context) {
        this.financialContext = context;
    }

    /**
     * DECISÃO DE DESIGN:
     * Este método permite ao cliente trocar o algoritmo (a Strategy)
     * em tempo de execução, a qualquer momento.
     */
    public void setStrategy(RiskStrategy strategy) {
        System.out.println("--- Estratégia alterada para: " + strategy.getClass().getSimpleName() + " ---");
        this.currentStrategy = strategy;
    }

    public void performRiskAnalysis() {
        if (currentStrategy == null) {
            System.out.println("ERRO: Nenhuma estratégia de análise de risco foi definida.");
            return;
        }

        String result = currentStrategy.calculateRisk(this.financialContext);
        System.out.println(result);
        System.out.println();
    }
}