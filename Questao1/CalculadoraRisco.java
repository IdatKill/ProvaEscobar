/**
 * Classe de Contexto (CalculadoraRisco)
 * * DECISÃO DE DESIGN - PADRÃO STRATEGY:
 * Escolhido para atender ao requisito de "intercambiabilidade de algoritmos em tempo de execução".
 * O padrão permite que a lógica de cálculo de risco varie independentemente do cliente que a utiliza.
 * * JUSTIFICATIVA SOLID:
 * 1. OCP (Open/Closed Principle): A classe está aberta para extensão (novos algoritmos de risco podem ser criados)
 * mas fechada para modificação (não precisamos alterar esta classe para adicionar novos riscos).
 * 2. SRP (Single Responsibility Principle): Esta classe foca apenas na execução e troca da estratégia,
 * delegando a lógica matemática complexa para as classes de estratégia.
 */
public class CalculadoraRisco {
    // O contexto requer injeção de dependência de uma estratégia.
    private iEstrategiaRisco estrategia;

    // Construtor que resolve a injeção de dependência
    public CalculadoraRisco(iEstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    // Método para alterar a estratégia em tempo de execução
    public void setEstrategia(iEstrategiaRisco novaEstrategia) {
        this.estrategia = novaEstrategia;
    }

    // Método que executa o algoritmo da estratégia atual
    public String executarCalculo(ContextoFinanceiro contexto) {
        // O método calcularRisco é assinado pela interface da estratégia
        // e implementado na estratégia concreta.
        return this.estrategia.calcularRisco(contexto);
    }
}