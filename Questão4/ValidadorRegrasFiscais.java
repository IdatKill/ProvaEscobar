public class ValidadorRegrasFiscais extends ValidadorHandler {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacao contexto) {
        // Restrição: Executar apenas se os anteriores passaram
        if (contexto.temErros()) {
            System.out.println("[Regras Fiscais] Pulando validação devido a erros anteriores.");
            return false;
        }

        System.out.println("[Regras Fiscais] Calculando impostos...");
        // Simula validação complexa
        return true;
    }
}