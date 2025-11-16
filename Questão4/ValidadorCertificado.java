public class ValidadorCertificado extends ValidadorHandler {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacao contexto) {
        System.out.println("[Certificado] Verificando assinatura digital...");
        if (!doc.isCertificadoValido()) {
            contexto.adicionarErro("Certificado expirado ou invalido");
            return false;
        }
        return true;
    }
}