package ex1;

import java.util.HashMap;
import java.util.Map;

/**
 * 2. O Contexto dos Dados (Parâmetros Financeiros):
 * Uma classe para encapsular o "contexto complexo com múltiplos
 * parâmetros financeiros" que precisa ser compartilhado entre os algoritmos.
 */
public class FinancialContext {
    private double portfolioValue;
    private double volatility;
    private Map<String, Double> assets;

    public FinancialContext(double portfolioValue, double volatility) {
        this.portfolioValue = portfolioValue;
        this.volatility = volatility;
        this.assets = new HashMap<>();
    }

    public double getPortfolioValue() {
        return portfolioValue;
    }

    public double getVolatility() {
        return volatility;
    }
}