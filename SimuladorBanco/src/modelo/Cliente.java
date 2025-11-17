package modelo;

public class Cliente {
    private static int contadorId = 1;
    private int id;
    private TipoCola tipo;
    private long tiempoLlegada;
    
    public Cliente(TipoCola tipo) {
        this.id = contadorId++;
        this.tipo = tipo;
        this.tiempoLlegada = System.currentTimeMillis();
    }
    
    public int getId() {
        return id;
    }
    
    public TipoCola getTipo() {
        return tipo;
    }
    
    public long getTiempoLlegada() {
        return tiempoLlegada;
    }
    
    @Override
    public String toString() {
        return "C" + id;
    }
}
