package modelo;

public class EstadisticasCola {
    private TipoCola tipo;
    private int clientesLlegaron;
    private int clientesAtendidos;
    private int clientesSinAtender;
    
    public EstadisticasCola(TipoCola tipo) {
        this.tipo = tipo;
        this.clientesLlegaron = 0;
        this.clientesAtendidos = 0;
        this.clientesSinAtender = 0;
    }
    
    public void incrementarLlegaron() {
        clientesLlegaron++;
    }
    
    public void incrementarAtendidos() {
        clientesAtendidos++;
    }
    
    public void calcularSinAtender(int enCola) {
        clientesSinAtender = enCola;
    }
    
    public TipoCola getTipo() {
        return tipo;
    }
    
    public int getClientesLlegaron() {
        return clientesLlegaron;
    }
    
    public int getClientesAtendidos() {
        return clientesAtendidos;
    }
    
    public int getClientesSinAtender() {
        return clientesSinAtender;
    }
    
    public void reiniciar() {
        clientesLlegaron = 0;
        clientesAtendidos = 0;
        clientesSinAtender = 0;
    }
}
