import java.util.HashMap;

public class SistemaBancarioLegado {
    
    // O método legado que recebe e retorna um HashMap
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        
        System.out.println("[LEGADO] Processando: " + parametros.get("NUM_CARTAO"));
        
        // Simula uma resposta
        HashMap<String, Object> resposta = new HashMap<>();
        resposta.put("STATUS_TX", "APROVADA");
        resposta.put("COD_AUTORIZACAO", "LEGACY_AUTH_12345");
        return resposta;
    }
}