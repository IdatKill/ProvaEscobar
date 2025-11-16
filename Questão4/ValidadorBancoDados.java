/**
 * Validador com capacidade de Rollback.
 * Implementa lógica para desfazer alterações se a cadeia falhar posteriormente.
 */
public class ValidadorBancoDados extends ValidadorHandler {
    private boolean inseriuRegistro = false;

    @Override
    public void validar(DocumentoFiscal doc, ContextoValidacao contexto) {
        // Sobrescreve o método template para permitir controle PÓS-execução do próximo (para rollback)
        
        // 1. Executa a inserção
        boolean sucesso = this.executarValidacao(doc, contexto);
        
        // 2. Passa para o próximo (SEFAZ)
        if (sucesso && proximo != null) {
            proximo.validar(doc, contexto);
        }

        // 3. Verifica se precisa de Rollback (se houve erro DEPOIS da minha inserção)
        if (inseriuRegistro && contexto.temErros()) {
            rollback(doc);
        }
    }

    @Override
    protected boolean executarValidacao(DocumentoFiscal doc, ContextoValidacao contexto) {
        if (contexto.temErros()) {
             System.out.println("[Banco de Dados] Pulando inserção devido a erros anteriores.");
             return false;
        }
        
        System.out.println("[Banco de Dados] Verificando duplicidade e inserindo pré-registro...");
        // Simula inserção
        this.inseriuRegistro = true; 
        return true;
    }

    private void rollback(DocumentoFiscal doc) {
        System.out.println("!!! [Banco de Dados] ROLLBACK: Removendo registro da NF " + doc.getNumero());
        this.inseriuRegistro = false;
    }
}