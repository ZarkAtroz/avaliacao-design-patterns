package ex1;

/**
 * 3. Implementação Concreta (Stress Testing):
 */
public class StressTestingStrategy implements RiskStrategy {
    @Override
    public String calculateRisk(FinancialContext context) {
        return "[ALGORITMO: Stress Testing] - Executando cenários de estresse (dummy)... Risco Elevado.";
    }
}