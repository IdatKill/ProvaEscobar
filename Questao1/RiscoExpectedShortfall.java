/**
 * Estratégia Concreta: Expected Shortfall (ES)
 * Implementa a interface iEstrategiaRisco com seu cálculo (dummy) específico.
 */
public class RiscoExpectedShortfall implements iEstrategiaRisco {
    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {
        // Cálculo dummy
        return "Calculando 'Expected Shortfall' no período de " + contexto.periodoDias + " dias.";
    }
}