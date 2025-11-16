public class Main {
    public static void main(String[] args) {
        UsinaNuclear usina = new UsinaNuclear();

        // 1. Inicia operação normal
        System.out.println("--- Iniciando Operação ---");
        usina.setDadosSensores(150, true, false); // Normal

        // 2. Aquece para Amarelo
        System.out.println("\n--- Aumento de Temperatura ---");
        usina.setDadosSensores(350, true, false); // Vai para Alerta Amarelo

        // 3. Aquece para Vermelho (com tempo excedido)
        System.out.println("\n--- Situação Crítica ---");
        usina.setDadosSensores(450, true, true); // Vai para Alerta Vermelho

        // 4. Falha no resfriamento -> Emergência
        System.out.println("\n--- Falha no Sistema ---");
        usina.setDadosSensores(450, false, true); // Vai para Emergência
        
        // 5. Teste de segurança (tenta voltar mas Emergência trava)
        usina.setDadosSensores(200, true, false); 

        // 6. Modo Manutenção
        System.out.println("\n--- Ativando Manutenção ---");
        usina.ativarManutencao();
        usina.setDadosSensores(9000, false, true); // Ignora alertas
    }
}