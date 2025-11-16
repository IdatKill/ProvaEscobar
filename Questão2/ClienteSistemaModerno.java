public class ClienteSistemaModerno {
    public static void main(String[] args) {
        
        // O cliente só conhece a interface moderna (ProcessadorTransacoes)
        // Ele não sabe que o "AdaptadorBancario" existe, nem o "SistemaBancarioLegado"
        
        ProcessadorTransacoes processador = new AdaptadorBancario(new SistemaBancarioLegado());

        // O cliente faz a chamada do jeito moderno e fácil
        RespostaAutorizacao resposta = processador.autorizar("1234-5678-9012-3456", 150.00, "EUR");

        System.out.println(resposta);
    }
}