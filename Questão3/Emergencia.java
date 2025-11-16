public class Emergencia implements EstadoUsina {
    @Override
    public void verificarMonitoramento(UsinaNuclear usina) {
        System.out.println("!!! EVACUAR USINA - CONTENÇÃO CRÍTICA !!!");
        // Emergência é um estado final/bloqueante. 
        // Não volta automaticamente para normalidade por segurança.
    }
}