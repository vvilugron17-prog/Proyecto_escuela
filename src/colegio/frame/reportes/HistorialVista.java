package colegio.frame.reportes;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Operacion;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Ventana que muestra todas las operaciones registradas.
public class HistorialVista extends BaseFrame {

    private DefaultTableModel modelo;
    private JTable tabla;
    private JLabel lblEstado;

    public HistorialVista(Colegio colegio) {
        super("Gestión escolar - Historial", colegio);
        construirVista();
        actualizarTabla();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Historial de operaciones"), BorderLayout.NORTH);
        modelo = crearModelo(new String[]{"Número", "Tipo de operación", "Descripción", "ID del alumno"});
        tabla = crearTabla(modelo);
        tabla.setAutoCreateRowSorter(true);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        lblEstado = crearEtiqueta(" ");
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBotones.setBackground(Estilo.FONDO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);
        panelBotones.add(lblEstado);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.SOUTH);

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new ReportesVista(colegio));
        });
    }

    private void actualizarTabla() {
        limpiarTabla(modelo);
        int numero = 1;
        for (Operacion operacion : colegio.getHistorial()) {
            String idAlumno = operacion.getIdAlumno();
            if (idAlumno == null || idAlumno.trim().isEmpty()) {
                idAlumno = "General";
            }
            modelo.addRow(new Object[]{numero, operacion.getTipo(),
                operacion.getDescripcion(), idAlumno});
            numero++;
        }
        mostrarCantidad(lblEstado, modelo, "operaciones");
    }
}
