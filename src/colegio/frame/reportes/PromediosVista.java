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
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

// Ventana independiente con el gráfico de promedios.
public class PromediosVista extends BaseFrame {

    private JPanel panelContenedorGrafico;
    private JLabel lblEstado;

    public PromediosVista(Colegio colegio) {
        super("Gestión escolar - Promedios", colegio);
        construirVista();
        actualizarGrafico();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Promedios de alumnos"), BorderLayout.NORTH);
        panelContenedorGrafico = new JPanel(new BorderLayout());
        panelContenedorGrafico.setBackground(Estilo.FONDO);
        add(panelContenedorGrafico, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInferior.setBackground(Estilo.FONDO);
        lblEstado = crearEtiqueta(" ");
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);
        panelInferior.add(lblEstado);
        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new ReportesVista(colegio));
        });
    }

    private void actualizarGrafico() {
        DefaultCategoryDataset datos = new DefaultCategoryDataset();
        for (Alumno alumno : colegio.getAlumnos()) {
            if (!alumno.getNotas().isEmpty()) {
                String nombre = alumno.getNombre() + " " + alumno.getApellido()
                        + " (" + alumno.obtenerId() + ")";
                datos.addValue(alumno.getPromedioNotas(), "Promedio", nombre);
            }
        }

        panelContenedorGrafico.removeAll();
        if (datos.getColumnCount() == 0) {
            lblEstado.setText("No existen promedios disponibles.");
        } else {
            JFreeChart grafico = ChartFactory.createBarChart(
                    "Promedio de notas por alumno", "Alumno", "Promedio", datos);
            panelContenedorGrafico.add(new ChartPanel(grafico), BorderLayout.CENTER);
            lblEstado.setText("Gráfico cargado.");
        }
        panelContenedorGrafico.revalidate();
        panelContenedorGrafico.repaint();
    }
}
