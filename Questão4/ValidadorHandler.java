import java.util.Random;

/**
 * Classe Abstrata do Chain of Responsibility.
 * * * DECISÃO DE DESIGN - PADRÕES UTILIZADOS:
 * 1. Chain of Responsibility: Permite encadear validadores (Schema -> Certificado -> Banco -> etc)
 * desacoplando o remetente (Main) de quem valida. Facilita mudar a ordem ou adicionar regras.
 * 2. Template Method: O método 'validar' define o esqueleto do algoritmo (verificar circuit breaker,
 * executar validação, chamar próximo), enquanto as subclasses implementam apenas a regra específica.
 * * * JUSTIFICATIVA SOLID:
 * - OCP (Open/Closed): Podemos adicionar novos validadores sem mexer nesta classe ou nos outros validadores.
 * - SRP (Single Responsibility): Esta classe gerencia apenas o FLUXO da cadeia, não as regras de negócio.
 */
public abstract class ValidadorHandler {
    protected ValidadorHandler proximo;
    
    // Limite do Circuit Breaker
    private static final int LIMITE_FALHAS = 3;

    public void setProximo(ValidadorHandler proximo) {
        this.proximo = proximo;
    }

    public void validar(DocumentoFiscal doc, ContextoValidacao contexto) {
        // 1. Circuit Breaker: Se atingiu 3 falhas, interrompe a cadeia.
        if (contexto.getContagemFalhas() >= LIMITE_FALHAS) {
            System.out.println("[" + this.getClass().getSimpleName() + "] Circuit Breaker ativado. Validacao interrompida.");
            return;
        }

        // 2. Timeout e Execução
        try {
            long inicio = System.currentTimeMillis();
            
            // Delega para a implementação concreta
            boolean aprovado = executarValidacao(doc, contexto);
            
            // Simulação de Timeout Check
            if (System.currentTimeMillis() - inicio > 2000) {
                throw new RuntimeException("Timeout excedido no validador");
            }

            // 3. Lógica de Encadeamento
            if (deveContinuar(aprovado, contexto) && proximo != null) {
                proximo.validar(doc, contexto);
            }

        } catch (Exception e) {
            contexto.adicionarErro("Erro de execucao: " + e.getMessage());
        }
    }

    // Método abstrato que cada validador concreto deve implementar
    protected abstract boolean executarValidacao(DocumentoFiscal doc, ContextoValidacao contexto);

    // Hook para controlar se chama o próximo (padrão: continua mesmo se falhar, a menos que circuit breaker pare)
    protected boolean deveContinuar(boolean aprovado, ContextoValidacao contexto) {
        return true; 
    }
    
    // Helper para simular tempo de processamento
    protected void simularProcessamento(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {}
    }
}