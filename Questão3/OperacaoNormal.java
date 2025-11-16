public class OperacaoNormal implements EstadoUsina {
    @Override
    public void verificarMonitoramento(UsinaNuclear usina) {
        // Regra: > 300 vai para Amarelo
        if (usina.getTemperatura() > 300) {
            usina.setEstado(new AlertaAmarelo());
        }
    }
}