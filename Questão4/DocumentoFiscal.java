public class DocumentoFiscal {
    private String numero;
    private String xml;
    private boolean certificadoValido;
    
    public DocumentoFiscal(String numero, String xml, boolean certificadoValido) {
        this.numero = numero;
        this.xml = xml;
        this.certificadoValido = certificadoValido;
    }
    
    // Getters
    public String getNumero() { return numero; }
    public String getXml() { return xml; }
    public boolean isCertificadoValido() { return certificadoValido; }
}