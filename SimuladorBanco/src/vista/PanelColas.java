package vista;

import javax.swing.*;
import modelo.Cliente;
import modelo.TipoCola;
import java.awt.*;
import java.util.Queue;

public class PanelColas extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private JPanel panelPreferencial;
    private JPanel panelIntermedia;
    private JPanel panelRegular;
    
    private JPanel contenedorClientesPref;
    private JPanel contenedorClientesInter;
    private JPanel contenedorClientesReg;
    
    public PanelColas() {
        setLayout(new GridLayout(1, 3, 10, 0));
        setBorder(BorderFactory.createTitledBorder("Colas de Atención"));
        
        // Crear los tres paneles de colas
        panelPreferencial = crearPanelCola("Preferencial", new Color(173, 216, 230));
        add(panelPreferencial);
        
        panelIntermedia = crearPanelCola("Intermedia", new Color(255, 255, 204));
        add(panelIntermedia);
        
        panelRegular = crearPanelCola("Regular", new Color(204, 255, 204));
        add(panelRegular);
        
        // Obtener referencias a los contenedores de clientes
        contenedorClientesPref = obtenerContenedorClientes(panelPreferencial);
        contenedorClientesInter = obtenerContenedorClientes(panelIntermedia);
        contenedorClientesReg = obtenerContenedorClientes(panelRegular);
    }
    
    private JPanel crearPanelCola(String titulo, Color colorFondo) {
        JPanel panel = new JPanel();
        panel.setBackground(colorFondo);
        panel.setLayout(new BorderLayout());
        
        // Título de la cola
        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        // Panel contenedor de clientes con scroll
        JPanel contenedorClientes = new JPanel();
        contenedorClientes.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        contenedorClientes.setBackground(colorFondo);
        
        JScrollPane scroll = new JScrollPane(contenedorClientes);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(colorFondo);
        panel.add(scroll, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel obtenerContenedorClientes(JPanel panelCola) {
        // El contenedor de clientes está dentro del JScrollPane
        JScrollPane scroll = (JScrollPane) panelCola.getComponent(1);
        JViewport viewport = scroll.getViewport();
        return (JPanel) viewport.getView();
    }
    
    // Actualizar visualización de una cola específica
    public void actualizarCola(TipoCola tipo, Queue<Cliente> clientes) {
        JPanel contenedor = null;
        Color colorFondo = null;
        
        switch(tipo) {
            case PREFERENCIAL:
                contenedor = contenedorClientesPref;
                colorFondo = new Color(173, 216, 230);
                break;
            case INTERMEDIA:
                contenedor = contenedorClientesInter;
                colorFondo = new Color(255, 255, 204);
                break;
            case REGULAR:
                contenedor = contenedorClientesReg;
                colorFondo = new Color(204, 255, 204);
                break;
        }
        
        if (contenedor != null) {
            contenedor.removeAll();
            
            // Agregar cada cliente como un label
            for (Cliente cliente : clientes) {
                JLabel lblCliente = new JLabel(cliente.toString());
                lblCliente.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                lblCliente.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
                lblCliente.setBackground(Color.WHITE);
                lblCliente.setOpaque(true);
                contenedor.add(lblCliente);
            }
            
            contenedor.revalidate();
            contenedor.repaint();
        }
    }
    
    // Limpiar todas las colas
    public void limpiarColas() {
        contenedorClientesPref.removeAll();
        contenedorClientesInter.removeAll();
        contenedorClientesReg.removeAll();
        
        contenedorClientesPref.revalidate();
        contenedorClientesInter.revalidate();
        contenedorClientesReg.revalidate();
        
        contenedorClientesPref.repaint();
        contenedorClientesInter.repaint();
        contenedorClientesReg.repaint();
    }
}
