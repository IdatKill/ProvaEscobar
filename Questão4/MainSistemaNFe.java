public class MainSistemaNFe {
    public static void main(String[] args) {
        // 1. Configuração da Cadeia (Chain)
        ValidadorHandler v1_Schema = new ValidadorSchema();
        ValidadorHandler v2_Cert = new ValidadorCertificado();
        ValidadorHandler v3_Fiscal = new ValidadorRegrasFiscais();
        ValidadorHandler v4_DB = new ValidadorBancoDados();
        ValidadorHandler v5_SEFAZ = new ValidadorSEFAZ();

        // Encadeamento: 1 -> 2 -> 3 -> 4 -> 5
        v1_Schema.setProximo(v2_Cert);
        v2_Cert.setProximo(v3_Fiscal);
        v3_Fiscal.setProximo(v4_DB);
        v4_DB.setProximo(v5_SEFAZ);

        // --- TESTE 1: Sucesso ---
        System.out.println("\n--- Teste 1: Documento Válido ---");
        DocumentoFiscal docOk = new DocumentoFiscal("1001", "<xml>ok</xml>", true);
        ContextoValidacao ctxOk = new ContextoValidacao();
        v1_Schema.validar(docOk, ctxOk);
        
        // --- TESTE 2: Rollback do Banco ---
        // Vamos simular um erro na SEFAZ (último passo) para forçar o DB (penúltimo) a fazer rollback
        System.out.println("\n--- Teste 2: Falha na SEFAZ com Rollback no DB ---");
        DocumentoFiscal docErroSefaz = new DocumentoFiscal("999", "<xml>ok</xml>", true); // "999" força erro no validador SEFAZ
        ContextoValidacao ctxRollback = new ContextoValidacao();
        v1_Schema.validar(docErroSefaz, ctxRollback);

        // --- TESTE 3: Circuit Breaker ---
        System.out.println("\n--- Teste 3: Circuit Breaker (Múltiplos Erros) ---");
        // Documento inválido em tudo
        DocumentoFiscal docFalhaTotal = new DocumentoFiscal("000", null, false);
        ContextoValidacao ctxBreaker = new ContextoValidacao();
        
        // Forçamos erros manuais para testar o contador antes de iniciar
        ctxBreaker.adicionarErro("Erro 1 Simulado");
        ctxBreaker.adicionarErro("Erro 2 Simulado");
        
        // Ao rodar a cadeia, o primeiro validador deve falhar e acionar o breaker (3º erro)
        v1_Schema.validar(docFalhaTotal, ctxBreaker);
    }
}