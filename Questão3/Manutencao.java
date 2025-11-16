public class Manutencao implements EstadoUsina {
    @Override
    public void verificarMonitoramento(UsinaNuclear usina) {
        System.out.println("Sistema em manutenção. Sensores ignorados.");
        // Pode ter lógica para voltar a Desligada manualmente
    }
}