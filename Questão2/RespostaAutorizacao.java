public class RespostaAutorizacao {
    public final boolean autorizada;
    public final String codigo;

    public RespostaAutorizacao(boolean autorizada, String codigo) {
        this.autorizada = autorizada;
        this.codigo = codigo;
    }

    @Override
    public String toString() {
        return "[MODERNO] Autorizada: " + autorizada + " | Código: " + codigo;
    }
}