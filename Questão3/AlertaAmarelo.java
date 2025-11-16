public class AlertaAmarelo implements EstadoUsina {
    @Override
    public void verificarMonitoramento(UsinaNuclear usina) {
        // Regra: > 400 E tempo excedido -> Vermelho
        if (usina.getTemperatura() > 400 && usina.isTempoCriticoExcedido()) {
            usina.setEstado(new AlertaVermelho());
        } 
        // Bidirecional: Se esfriar, volta para Normal
        else if (usina.getTemperatura() <= 300) {
            usina.setEstado(new OperacaoNormal());
        }
    }
}