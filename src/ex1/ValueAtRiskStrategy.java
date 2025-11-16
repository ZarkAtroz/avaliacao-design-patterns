package ex1;

/**
 * 3. Implementação Concreta (Value at Risk):
 * Em conformidade com o Princípio Aberto/Fechado (OCP):
 * Novos algoritmos podem ser adicionados sem alterar o ex1.RiskAnalyzer.
 */
public class ValueAtRiskStrategy implements RiskStrategy {
    @Override
    public String calculateRisk(FinancialContext context) {
        double var = context.getPortfolioValue() * context.getVolatility() * 0.05;
        return String.format("[ALGORITMO: Value at Risk (VaR)] - Risco calculado (dummy): %.2f", var);
    }
}