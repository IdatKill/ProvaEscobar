/**
 * Interface Strategy (iEstrategiaRisco)
 * Define o método que todos os algoritmos de cálculo de risco devem implementar.
 * Isso permite que o contexto (CalculadoraRisco) trate todos os algoritmos
 * de forma polimórfica, seguindo o princípio da Inversão de Dependência (SOLID).
 */
public interface iEstrategiaRisco {
    // Assinatura do método que será exposto para os consumidores
    // Recebe o contexto financeiro para realizar o cálculo.
    public String calcularRisco(ContextoFinanceiro contexto);
}