public class AlertaVermelho implements EstadoUsina {
    @Override
    public void verificarMonitoramento(UsinaNuclear usina) {
        // Regra crítica: Falha no resfriamento -> EMERGÊNCIA
        if (!usina.isResfriamentoFuncional()) {
            usina.setEstado(new Emergencia());
        }
        // Bidirecional: Se temperatura cair abaixo de 400, volta para Amarelo
        else if (usina.getTemperatura() <= 400) {
            usina.setEstado(new AlertaAmarelo());
        }
    }
}