/**
 * Estratégia Concreta: Value at Risk (VaR)
 * Implementa a interface iEstrategiaRisco com seu cálculo (dummy) específico.
 */
public class RiscoVaR implements iEstrategiaRisco {
    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {
        // Cálculo dummy
        return "Calculando 'Value at Risk' para o portfólio de R$" + contexto.valorPortfolio;
    }
}