public class UsinaNuclear {
    private EstadoUsina estadoAtual;
    
    // Sensores (Variáveis de contexto)
    private double temperatura;
    private boolean resfriamentoFuncional;
    private boolean tempoCriticoExcedido; // Simula os "> 30 segundos"

    public UsinaNuclear() {
        // Estado inicial seguro
        this.estadoAtual = new Desligada(); 
        this.resfriamentoFuncional = true;
    }

    public void setEstado(EstadoUsina novoEstado) {
        System.out.println("Transição: " + this.estadoAtual.getClass().getSimpleName() + 
                           " -> " + novoEstado.getClass().getSimpleName());
        this.estadoAtual = novoEstado;
    }

    // Método chamado pelo loop de controle para verificar sensores
    public void monitorar() {
        this.estadoAtual.verificarMonitoramento(this);
    }

    // Modo manutenção (Sobrescrita manual)
    public void ativarManutencao() {
        setEstado(new Manutencao());
    }
    
    // Atualiza sensores (Simulação)
    public void setDadosSensores(double temp, boolean resfriamentoOk, boolean tempoExcedido) {
        this.temperatura = temp;
        this.resfriamentoFuncional = resfriamentoOk;
        this.tempoCriticoExcedido = tempoExcedido;
        monitorar(); // Verifica se precisa mudar de estado
    }

    // Getters para os Estados lerem
    public double getTemperatura() { return temperatura; }
    public boolean isResfriamentoFuncional() { return resfriamentoFuncional; }
    public boolean isTempoCriticoExcedido() { return tempoCriticoExcedido; }
}