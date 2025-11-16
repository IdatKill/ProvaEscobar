/**
 * Interface State (EstadoUsina)
 * * DECISÃO DE DESIGN - PADRÃO STATE:
 * Escolhido porque o comportamento da usina e as regras de transição mudam drasticamente
 * dependendo do estado atual. Evita condicionais gigantes (if/else/switch) no contexto.
 * * JUSTIFICATIVA SOLID (OCP/SRP):
 * Cada estado é responsável apenas por sua própria lógica de transição (SRP).
 * Novos estados podem ser adicionados sem quebrar o Contexto (OCP).
 */
public interface EstadoUsina {
    void verificarMonitoramento(UsinaNuclear usina);
}