package ex1;

/**
 * 1. A Interface Strategy (ex1.RiskStrategy):
 * Define o contrato que todos os algoritmos de cálculo de risco devem seguir.
 * Isso permite que o 'Contexto' (ex1.RiskAnalyzer) trate todos os algoritmos
 * de forma uniforme, em conformidade com o Princípio de Inversão de 
 * Dependência (DIP).
 */
public interface RiskStrategy {
    String calculateRisk(FinancialContext context);
}