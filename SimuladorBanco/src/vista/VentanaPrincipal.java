package vista;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;
import modelo.*;

public class VentanaPrincipal extends JFrame implements SimuladorBanco.SimuladorListener {
    private static final long serialVersionUID = 1L;
    
    private JPanel contentPane;
    private PanelColas panelColas;
    private PanelControl panelControl;
    private PanelEstadisticas panelEstadisticas;
    
    private SimuladorBanco simulador;
    
    public VentanaPrincipal() {
        setTitle("Simulador de Atención a Clientes - Banco");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 600);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);
        
        // Panel central (Colas)
        panelColas = new PanelColas();
        contentPane.add(panelColas, BorderLayout.CENTER);
        
        // Panel inferior (Controles)
        panelControl = new PanelControl();
        contentPane.add(panelControl, BorderLayout.SOUTH);
        
        // Panel derecho (Estadísticas)
        panelEstadisticas = new PanelEstadisticas();
        contentPane.add(panelEstadisticas, BorderLayout.EAST);
        
        // Crear el simulador
        simulador = new SimuladorBanco();
        simulador.setListener(this);
        
        // Configurar listeners de botones
        configurarEventos();
    }
    
    private void configurarEventos() {
        // Botón Iniciar
        panelControl.getBtnIniciar().addActionListener(e -> iniciarSimulacion());
        
        // Botón Pausar/Reanudar
        panelControl.getBtnPausar().addActionListener(e -> pausarReanudarSimulacion());
        
        // Botón Reiniciar
        panelControl.getBtnReiniciar().addActionListener(e -> reiniciarSimulacion());
    }
    
    private void iniciarSimulacion() {
        try {
            // Obtener tiempo de simulación
            int tiempo = Integer.parseInt(panelControl.getTiempoSimulacion());
            
            if (tiempo <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "El tiempo debe ser mayor a 0", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Obtener nivel de probabilidad
            String nivelStr = panelControl.getNivelProbabilidad();
            NivelProbabilidad nivel;
            switch(nivelStr) {
                case "Baja": nivel = NivelProbabilidad.BAJA; break;
                case "Media": nivel = NivelProbabilidad.MEDIA; break;
                case "Alta": nivel = NivelProbabilidad.ALTA; break;
                default: nivel = NivelProbabilidad.BAJA;
            }
            
            simulador.setNivelProbabilidad(nivel);
            simulador.iniciarSimulacion(tiempo);
            
            panelControl.setEstado("Simulación en curso...");
            panelControl.habilitarControlesSimulacion();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Tiempo inválido. Ingrese un número entero.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void pausarReanudarSimulacion() {
        if (simulador.isSimulacionPausada()) {
            simulador.reanudarSimulacion();
            panelControl.getBtnPausar().setText("Pausar");
            panelControl.setEstado("Simulación en curso...");
        } else {
            simulador.pausarSimulacion();
            panelControl.getBtnPausar().setText("Reanudar");
            panelControl.setEstado("Simulación pausada");
        }
    }
    
    private void reiniciarSimulacion() {
        simulador.reiniciar();
        panelColas.limpiarColas();
        panelEstadisticas.reiniciarEstadisticas();
        panelControl.setEstado("Esperando inicio...");
        panelControl.habilitarControlesInicio();
        panelControl.getBtnPausar().setText("Pausar");
    }
    
    // Implementación de SimuladorListener
    @Override
    public void onActualizacionColas() {
        // Actualizar visualización de cada cola
        for (TipoCola tipo : TipoCola.values()) {
            panelColas.actualizarCola(tipo, simulador.getCola(tipo).getCola());
        }
    }
    
    @Override
    public void onActualizacionEstadisticas() {
        // Actualizar tabla de estadísticas
        for (TipoCola tipo : TipoCola.values()) {
            panelEstadisticas.actualizarEstadisticas(tipo, simulador.getEstadisticas(tipo));
        }
    }
    
    @Override
    public void onSimulacionFinalizada() {
        panelControl.setEstado("Simulación finalizada");
        panelControl.habilitarControlesInicio();
        JOptionPane.showMessageDialog(this, 
            "La simulación ha finalizado. Revisa las estadísticas finales.", 
            "Simulación Completada", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public void onActualizacionTiempo(int segundosRestantes) {
        panelControl.setEstado("Tiempo restante: " + segundosRestantes + "s");
    }
}
