public interface ProcessadorTransacoes {
    // O método "bonito" que o cliente usa
    RespostaAutorizacao autorizar(String cartao, double valor, String moeda);
}