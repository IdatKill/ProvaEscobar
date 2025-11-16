/**
 * Estratégia Concreta: Stress Testing
 * Implementa a interface iEstrategiaRisco com seu cálculo (dummy) específico.
 */
public class RiscoStressTesting implements iEstrategiaRisco {
    @Override
    public String calcularRisco(ContextoFinanceiro contexto) {
        // Cálculo dummy
        return "Executando 'Stress Testing' com taxa de juros de " + contexto.taxaJuros;
    }
}