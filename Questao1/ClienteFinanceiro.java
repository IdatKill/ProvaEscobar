public class ClienteFinanceiro {
    public static void main(String[] args) {
        // Cria o objeto de contexto financeiro
        ContextoFinanceiro contexto = new ContextoFinanceiro(1000000.0, 90, 0.05);

        // Constrói o contexto com a estratégia inicial (VaR)
        CalculadoraRisco calculadora = new CalculadoraRisco(new RiscoVaR());
        
        System.out.println("Executando primeira estratégia:");
        System.out.println(calculadora.executarCalculo(contexto));

        // Altera a estratégia em tempo de execução para Stress Testing
        System.out.println("\n--- Trocando de algoritmo ---");
        calculadora.setEstrategia(new RiscoStressTesting());

        // Executa novamente o algoritmo com a nova estratégia
        System.out.println("Executando segunda estratégia:");
        System.out.println(calculadora.executarCalculo(contexto));
        
        // Altera a estratégia em tempo de execução para Expected Shortfall
        System.out.println("\n--- Trocando de algoritmo ---");
        calculadora.setEstrategia(new RiscoExpectedShortfall());

        // Executa novamente o algoritmo com a nova estratégia
        System.out.println("Executando terceira estratégia:");
        System.out.println(calculadora.executarCalculo(contexto));
    }
}