import java.util.HashMap;

/**
 * Classe Adapter (AdaptadorBancario)
 * * DECISÃO DE DESIGN - PADRÃO ADAPTER:
 * Escolhido para resolver o problema de "interfaces incompatíveis".
 * Permite que o Sistema Moderno (Cliente) colabore com o Sistema Legado (Adaptee)
 * sem que o código do cliente precise ser alterado para lidar com HashMaps complexos.
 * * * JUSTIFICATIVA SOLID:
 * 1. SRP (Single Responsibility Principle): Esta classe tem a responsabilidade única de tradução 
 * de dados (converter tipos e formatos) entre os dois mundos. Não contém lógica de negócio.
 * 2. OCP (Open/Closed Principle): O código cliente permanece fechado para modificação. Se o legado mudar,
 * apenas este adaptador precisa ser alterado ou estendido.
 * 3. DIP (Dependency Inversion Principle): O cliente depende da abstração (ProcessadorTransacoes),
 * não da classe concreta do legado.
 */

// 1. Implementa a interface moderna
public class AdaptadorBancario implements ProcessadorTransacoes {

    // 2. Contém o sistema legado
    private SistemaBancarioLegado sistemaLegado;

    public AdaptadorBancario(SistemaBancarioLegado legado) {
        this.sistemaLegado = legado;
    }

    // 3. Implementa o método moderno fazendo a TRADUÇÃO
    @Override
    public RespostaAutorizacao autorizar(String cartao, double valor, String moeda) {
        
        // === TRADUZINDO A IDA ===
        // Converte os dados modernos para o formato legado (HashMap)
        HashMap<String, Object> parametrosLegados = new HashMap<>();
        parametrosLegados.put("NUM_CARTAO", cartao);
        parametrosLegados.put("VALOR_TX", valor);
        
        // Restrição: Converte a moeda BRL=3, USD=1, EUR=2
        if (moeda.equals("BRL")) {
            parametrosLegados.put("COD_MOEDA", 3);
        } else if (moeda.equals("USD")) {
            parametrosLegados.put("COD_MOEDA", 1);
        } else if (moeda.equals("EUR")) {
            parametrosLegados.put("COD_MOEDA", 2);
        }
        
        // Restrição: Adiciona campo obrigatório que não existe no moderno
        parametrosLegados.put("COD_LOJA_OBRIGATORIO", 999);
        
        // 4. CHAMA O LEGADO com os dados traduzidos
        HashMap<String, Object> respostaLegada = sistemaLegado.processarTransacao(parametrosLegados);

        // === TRADUZINDO A VOLTA (BIDIRECIONAL) ===
        // Converte a resposta legada (HashMap) para o objeto moderno
        String status = (String) respostaLegada.get("STATUS_TX");
        String codigo = (String) respostaLegada.get("COD_AUTORIZACAO");
        
        if ("APROVADA".equals(status)) {
            return new RespostaAutorizacao(true, codigo);
        } else {
            return new RespostaAutorizacao(false, null);
        }
    }
}