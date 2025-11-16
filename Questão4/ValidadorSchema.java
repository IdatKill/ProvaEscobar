public class ValidadorSchema extends ValidadorHandler {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacao contexto) {
        System.out.println("[Schema] Validando XSD...");
        // Lógica Dummy
        if (doc.getXml() == null || doc.getXml().isEmpty()) {
            contexto.adicionarErro("XML Invalido");
            return false;
        }
        return true;
    }
}