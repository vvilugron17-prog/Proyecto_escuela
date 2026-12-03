package colegio.frame.reportes;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Alumno;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Ventana con el ranking que entrega el backend.
public class RankingVista extends BaseFrame {

    private DefaultTableModel modelo;
    private JTable tabla;
    private JLabel lblEstado;

    public RankingVista(Colegio colegio) {
        super("Gestión escolar - Ranking", colegio);
        construirVista();
        actualizarTabla();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Ranking de alumnos"), BorderLayout.NORTH);
        modelo = crearModelo(new String[]{"Posición", "ID", "Nombre", "Apellido", "Cantidad de notas", "Promedio"});
        tabla = crearTabla(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        lblEstado = crearEtiqueta(" ");
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInferior.setBackground(Estilo.FONDO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);
        panelInferior.add(lblEstado);
        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new ReportesVista(colegio));
        });
    }

    private void actualizarTabla() {
        limpiarTabla(modelo);
        int posicion = 1;
        for (Alumno alumno : colegio.obtenerRankingAlumnos()) {
            int cantidadNotas = alumno.getNotas().size();
            String promedio = "Sin notas";
            if (cantidadNotas > 0) {
                promedio = String.format("%.2f", alumno.getPromedioNotas());
            }
            modelo.addRow(new Object[]{posicion, alumno.obtenerId(), alumno.getNombre(),
                alumno.getApellido(), cantidadNotas, promedio});
            posicion++;
        }
        if (modelo.getRowCount() == 0) {
            lblEstado.setText("No hay alumnos registrados.");
        } else {
            lblEstado.setText("Ranking cargado.");
        }
    }
}
