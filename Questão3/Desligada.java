public class Desligada implements EstadoUsina {
    @Override
    public void verificarMonitoramento(UsinaNuclear usina) {
        // Regra simples: Se ligar e temp estiver normal, vai para Operação
        if (usina.getTemperatura() > 0 && usina.getTemperatura() < 300) {
            usina.setEstado(new OperacaoNormal());
        }
    }
}