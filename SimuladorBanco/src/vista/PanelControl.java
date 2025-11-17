package vista;

import javax.swing.*;
import java.awt.*;

public class PanelControl extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private JButton btnIniciar, btnPausar, btnReiniciar;
    private JTextField txtTiempoSimulacion;
    private JComboBox<String> comboProbabilidad;
    private JLabel lblEstado;
    
    public PanelControl() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        setBorder(BorderFactory.createTitledBorder("Controles de Simulación"));
        
        btnIniciar = new JButton("Iniciar");
        btnPausar = new JButton("Pausar");
        btnReiniciar = new JButton("Reiniciar");
        
        add(btnIniciar);
        add(btnPausar);
        add(btnReiniciar);
        
        add(new JLabel("Tiempo (s):"));
        txtTiempoSimulacion = new JTextField("60", 5);
        add(txtTiempoSimulacion);
        
        add(new JLabel("Probabilidad llegada:"));
        comboProbabilidad = new JComboBox<>(new String[] { "Baja", "Media", "Alta" });
        add(comboProbabilidad);
        
        lblEstado = new JLabel("Estado: Esperando inicio...");
        lblEstado.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        add(lblEstado);
        
        // Pausar está deshabilitado al inicio
        btnPausar.setEnabled(false);
    }
    
    // Getters para los componentes
    public JButton getBtnIniciar() {
        return btnIniciar;
    }
    
    public JButton getBtnPausar() {
        return btnPausar;
    }
    
    public JButton getBtnReiniciar() {
        return btnReiniciar;
    }
    
    public String getTiempoSimulacion() {
        return txtTiempoSimulacion.getText();
    }
    
    public String getNivelProbabilidad() {
        return (String) comboProbabilidad.getSelectedItem();
    }
    
    public void setEstado(String estado) {
        lblEstado.setText("Estado: " + estado);
    }
    
    public void habilitarControlesInicio() {
        btnIniciar.setEnabled(true);
        btnPausar.setEnabled(false);
        txtTiempoSimulacion.setEnabled(true);
        comboProbabilidad.setEnabled(true);
    }
    
    public void habilitarControlesSimulacion() {
        btnIniciar.setEnabled(false);
        btnPausar.setEnabled(true);
        txtTiempoSimulacion.setEnabled(false);
        comboProbabilidad.setEnabled(false);
    }
}
