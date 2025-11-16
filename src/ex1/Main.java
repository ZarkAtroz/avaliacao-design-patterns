package ex1;

/**
 * 5. O Cliente (Demonstração da Troca Dinâmica):
 * Este é o código que usa o ex1.RiskAnalyzer.
 * Ele controla qual estratégia usar e quando trocá-la.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Cria o contexto complexo de dados
        FinancialContext context = new FinancialContext(1_000_000.00, 0.15);

        // 2. Cria o analisador
        RiskAnalyzer analyzer = new RiskAnalyzer(context);

        // 3. Define a primeira estratégia (VaR) e executa
        analyzer.setStrategy(new ValueAtRiskStrategy());
        analyzer.performRiskAnalysis();

        // 4. Em outro momento, a regra de negócio muda e decide usar Stress Testing
        analyzer.setStrategy(new StressTestingStrategy());
        analyzer.performRiskAnalysis();

        // 5. A regra de negócio muda novamente
        analyzer.setStrategy(new ExpectedShortfallStrategy());
        analyzer.performRiskAnalysis();
    }
}