import java.util.ArrayList;
import java.util.List;

/**
 * Contexto que viaja através da cadeia.
 * Armazena erros, contagem de falhas (Circuit Breaker) e estado geral.
 */
public class ContextoValidacao {
    private List<String> erros = new ArrayList<>();
    private int contagemFalhas = 0;
    private boolean valido = true;

    public void adicionarErro(String erro) {
        this.erros.add(erro);
        this.contagemFalhas++;
        this.valido = false;
    }

    public boolean temErros() {
        return !valido;
    }

    public int getContagemFalhas() {
        return contagemFalhas;
    }

    public List<String> getErros() {
        return erros;
    }
}