package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.EstadisticasCola;
import modelo.TipoCola;
import java.awt.*;

public class PanelEstadisticas extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private JTable tablaEstadisticas;
    private DefaultTableModel modeloTabla;
    
    public PanelEstadisticas() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(250, 0));
        setBorder(BorderFactory.createTitledBorder("Estadísticas"));
        
        String[] columnas = { "Tipo", "Llegaron", "Atendidos", "Sin Atender" };
        Object[][] datos = {
            { "Preferencial", "-", "-", "-" },
            { "Intermedia", "-", "-", "-" },
            { "Regular", "-", "-", "-" }
        };
        
        modeloTabla = new DefaultTableModel(datos, columnas) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaEstadisticas = new JTable(modeloTabla);
        tablaEstadisticas.setEnabled(false);
        
        JScrollPane scroll = new JScrollPane(tablaEstadisticas);
        add(scroll, BorderLayout.CENTER);
    }
    
    // Actualizar estadísticas de una cola específica
    public void actualizarEstadisticas(TipoCola tipo, EstadisticasCola stats) {
        int fila = tipo.ordinal();
        modeloTabla.setValueAt(stats.getClientesLlegaron(), fila, 1);
        modeloTabla.setValueAt(stats.getClientesAtendidos(), fila, 2);
        modeloTabla.setValueAt(stats.getClientesSinAtender(), fila, 3);
    }
    
    // Reiniciar todas las estadísticas
    public void reiniciarEstadisticas() {
        for (int i = 0; i < 3; i++) {
            modeloTabla.setValueAt("-", i, 1);
            modeloTabla.setValueAt("-", i, 2);
            modeloTabla.setValueAt("-", i, 3);
        }
    }
}
