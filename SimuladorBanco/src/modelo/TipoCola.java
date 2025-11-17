package modelo;

public enum TipoCola {
    PREFERENCIAL("Preferencial"),
    INTERMEDIA("Intermedia"),
    REGULAR("Regular");
    
    private String nombre;
    
    TipoCola(String nombre) {
        this.nombre = nombre;
    }
    
    public String getNombre() {
        return nombre;
    }
}
