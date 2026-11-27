package colegio.frame.reportes;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;

import colegio.gestion.Colegio;
import colegio.modelo.Alumno;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

// TAREA 3. Aqui utilizamos la libreria externa
public class PromediosVista extends BaseFrame {

    private ChartPanel panelGrafico;

    
    public PromediosVista(Colegio colegio) {
        super("Gestion escolar - Promedios", colegio);
        construirVista();
        actualizarGrafico();
    }
    

    @Override
    public void mostrar() {
        setVisible(true);
    }

    //Crea la ventana donde se encuentra el gráfico con los promedios BOTON: Reportes -> Promedios
    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Promedios"), BorderLayout.NORTH);

        panelGrafico = new ChartPanel(crearGraficoPromedios()); //Llama al método para crear el gráfico con los promedios
        add(panelGrafico, BorderLayout.CENTER);

        JPanel panelBotones = crearPanelFormulario(); //Método llamado desde BaseFrame
        JButton btnActualizar = crearBoton("Actualizar", Estilo.PRIMARIO); //Botón para actualizar los promedios
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO); //Botón para volver al último menú
        panelBotones.add(btnActualizar);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.SOUTH);

        btnActualizar.addActionListener(e -> actualizarGrafico()); //Llama al método de actualizarGráfico
        btnVolver.addActionListener(e -> cambiarVentana(new ReportesVista(colegio))); //Vuelve al menú de ReportesVista
    }

    private void actualizarGrafico() {
        panelGrafico.setChart(crearGraficoPromedios());
    }

    private JFreeChart crearGraficoPromedios() {
        DefaultCategoryDataset datos = new DefaultCategoryDataset();
        //Recorre la lista de Alumnos con un ciclo for
        for (Alumno alumno : colegio.getAlumnos()) {
            if (!alumno.getNotas().isEmpty()) {
                String nombre = alumno.getNombre() + " " + alumno.getApellido(); //Nombre y apellido del alumno
                datos.addValue(alumno.getPromedioNotas(), "Promedio", nombre); //Promedio del alumno
            }
        }
        return ChartFactory.createBarChart("Promedio de notas por alumno",
                "Alumno", "Promedio", datos);
    }
}
