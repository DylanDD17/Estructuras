package modelo;

public enum NivelProbabilidad {
    BAJA(0.1, 0.05, 0.03, 0.2, 0.15, 0.1),
    MEDIA(0.3, 0.2, 0.15, 0.4, 0.3, 0.25),
    ALTA(0.5, 0.4, 0.35, 0.6, 0.5, 0.45);
    
    private double probLlegadaPreferencial;
    private double probLlegadaIntermedia;
    private double probLlegadaRegular;
    private double probAtencionPreferencial;
    private double probAtencionIntermedia;
    private double probAtencionRegular;
    
    NivelProbabilidad(double probLlegadaPref, double probLlegadaInter, double probLlegadaReg,
                      double probAtencionPref, double probAtencionInter, double probAtencionReg) {
        this.probLlegadaPreferencial = probLlegadaPref;
        this.probLlegadaIntermedia = probLlegadaInter;
        this.probLlegadaRegular = probLlegadaReg;
        this.probAtencionPreferencial = probAtencionPref;
        this.probAtencionIntermedia = probAtencionInter;
        this.probAtencionRegular = probAtencionReg;
    }
    
    public double getProbLlegada(TipoCola tipo) {
        switch(tipo) {
            case PREFERENCIAL: return probLlegadaPreferencial;
            case INTERMEDIA: return probLlegadaIntermedia;
            case REGULAR: return probLlegadaRegular;
            default: return 0.0;
        }
    }
    
    public double getProbAtencion(TipoCola tipo) {
        switch(tipo) {
            case PREFERENCIAL: return probAtencionPreferencial;
            case INTERMEDIA: return probAtencionIntermedia;
            case REGULAR: return probAtencionRegular;
            default: return 0.0;
        }
    }
}
