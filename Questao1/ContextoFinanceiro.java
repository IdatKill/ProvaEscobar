/**
 * Classe simples para carregar o "contexto complexo" com parâmetros
 * financeiros, que será compartilhado entre os algoritmos.
 */
public class ContextoFinanceiro {
    double valorPortfolio;
    int periodoDias;
    double taxaJuros;

    public ContextoFinanceiro(double valorPortfolio, int periodoDias, double taxaJuros) {
        this.valorPortfolio = valorPortfolio;
        this.periodoDias = periodoDias;
        this.taxaJuros = taxaJuros;
    }

    // Getters (seriam necessários se as classes de estratégia estivessem em pacotes diferentes)
}