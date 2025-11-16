public class ValidadorSEFAZ extends ValidadorHandler {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacao contexto) {
        // Restrição: Executar apenas se anteriores passaram
        if (contexto.temErros()) {
            System.out.println("[SEFAZ] Pulando consulta externa devido a erros anteriores.");
            return false;
        }

        System.out.println("[SEFAZ] Consultando serviço externo...");
        simularProcessamento(100); // Simula latência de rede
        
        // Simula uma falha aleatória na SEFAZ para testar o rollback do DB
        if (doc.getNumero().equals("999")) {
            contexto.adicionarErro("Rejeição SEFAZ: Erro desconhecido");
            return false;
        }
        return true;
    }
}