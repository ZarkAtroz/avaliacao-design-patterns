package ex1;

/**
 * 3. Implementação Concreta (Expected Shortfall):
 */
public class ExpectedShortfallStrategy implements RiskStrategy {
    @Override
    public String calculateRisk(FinancialContext context) {
        double es = context.getPortfolioValue() * context.getVolatility() * 0.08;
        return String.format("[ALGORITMO: Expected Shortfall (ES)] - Risco calculado (dummy): %.2f", es);
    }
}