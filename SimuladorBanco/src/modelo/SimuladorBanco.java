package modelo;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class SimuladorBanco {
    private Map<TipoCola, ColaClientes> colas;
    private Map<TipoCola, EstadisticasCola> estadisticas;
    private NivelProbabilidad nivelProbabilidad;
    private Random random;
    private Timer timer;
    private boolean simulacionActiva;
    private boolean simulacionPausada;
    private int tiempoRestante; // en segundos
    private SimuladorListener listener;
    
    public SimuladorBanco() {
        this.colas = new HashMap<>();
        this.estadisticas = new HashMap<>();
        this.random = new Random();
        this.simulacionActiva = false;
        this.simulacionPausada = false;
        
        // Inicializar las tres colas
        for (TipoCola tipo : TipoCola.values()) {
            colas.put(tipo, new ColaClientes(tipo));
            estadisticas.put(tipo, new EstadisticasCola(tipo));
        }
        
        // Nivel de probabilidad por defecto
        this.nivelProbabilidad = NivelProbabilidad.BAJA;
    }
    
    // Interfaz para notificar cambios a la vista
    public interface SimuladorListener {
        void onActualizacionColas();
        void onActualizacionEstadisticas();
        void onSimulacionFinalizada();
        void onActualizacionTiempo(int segundosRestantes);
    }
    
    public void setListener(SimuladorListener listener) {
        this.listener = listener;
    }
    
    public void setNivelProbabilidad(NivelProbabilidad nivel) {
        this.nivelProbabilidad = nivel;
    }
    
    // Iniciar la simulación
    public void iniciarSimulacion(int tiempoSegundos) {
        if (simulacionActiva) {
            return;
        }
        
        this.tiempoRestante = tiempoSegundos;
        this.simulacionActiva = true;
        this.simulacionPausada = false;
        
        // Timer que se ejecuta cada segundo
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (!simulacionPausada) {
                    ejecutarCicloSimulacion();
                    tiempoRestante--;
                    
                    if (listener != null) {
                        listener.onActualizacionTiempo(tiempoRestante);
                    }
                    
                    if (tiempoRestante <= 0) {
                        finalizarSimulacion();
                    }
                }
            }
        }, 0, 1000); // Ejecutar cada 1000ms (1 segundo)
    }
    
    // Ejecutar un ciclo de simulación
    private void ejecutarCicloSimulacion() {
        // 1. Intentar agregar clientes a cada cola según probabilidad
        for (TipoCola tipo : TipoCola.values()) {
            if (ocurreEvento(nivelProbabilidad.getProbLlegada(tipo))) {
                Cliente nuevoCliente = new Cliente(tipo);
                colas.get(tipo).agregarCliente(nuevoCliente);
                estadisticas.get(tipo).incrementarLlegaron();
            }
        }
        
        // 2. Intentar atender clientes de cada cola según probabilidad
        for (TipoCola tipo : TipoCola.values()) {
            ColaClientes cola = colas.get(tipo);
            if (!cola.estaVacia() && ocurreEvento(nivelProbabilidad.getProbAtencion(tipo))) {
                cola.atenderCliente();
                estadisticas.get(tipo).incrementarAtendidos();
            }
        }
        
        // 3. Notificar actualización a la vista
        if (listener != null) {
            listener.onActualizacionColas();
        }
    }
    
    // Determinar si ocurre un evento según probabilidad
    private boolean ocurreEvento(double probabilidad) {
        return random.nextDouble() <= probabilidad;
    }
    
    // Pausar la simulación
    public void pausarSimulacion() {
        simulacionPausada = true;
    }
    
    // Reanudar la simulación
    public void reanudarSimulacion() {
        simulacionPausada = false;
    }
    
    // Finalizar la simulación
    private void finalizarSimulacion() {
        simulacionActiva = false;
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        
        // Calcular clientes sin atender
        for (TipoCola tipo : TipoCola.values()) {
            int sinAtender = colas.get(tipo).getTamano();
            estadisticas.get(tipo).calcularSinAtender(sinAtender);
        }
        
        // Notificar finalización
        if (listener != null) {
            listener.onActualizacionEstadisticas();
            listener.onSimulacionFinalizada();
        }
    }
    
    // Reiniciar el simulador
    public void reiniciar() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        
        simulacionActiva = false;
        simulacionPausada = false;
        tiempoRestante = 0;
        
        // Limpiar colas y estadísticas
        for (TipoCola tipo : TipoCola.values()) {
            colas.get(tipo).limpiar();
            estadisticas.get(tipo).reiniciar();
        }
        
        // Notificar actualización
        if (listener != null) {
            listener.onActualizacionColas();
            listener.onActualizacionEstadisticas();
        }
    }
    
    // Getters
    public ColaClientes getCola(TipoCola tipo) {
        return colas.get(tipo);
    }
    
    public EstadisticasCola getEstadisticas(TipoCola tipo) {
        return estadisticas.get(tipo);
    }
    
    public boolean isSimulacionActiva() {
        return simulacionActiva;
    }
    
    public boolean isSimulacionPausada() {
        return simulacionPausada;
    }
    
    public int getTiempoRestante() {
        return tiempoRestante;
    }
}
