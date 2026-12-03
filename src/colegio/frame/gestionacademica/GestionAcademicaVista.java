package colegio.frame.gestionacademica;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;
import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

// Sección de gestión académica.
public class GestionAcademicaVista extends BaseFrame {

    public GestionAcademicaVista(Colegio colegio) {
        super("Gestión escolar - Gestión académica", colegio);
        construirVista();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Gestión académica"), BorderLayout.NORTH);

        // Las tres operaciones van una debajo de otra con scroll vertical,
        // para que ninguna quede aplastada en ventanas pequeñas.
        JPanel panelOperaciones = new JPanel();
        panelOperaciones.setLayout(new BoxLayout(panelOperaciones, BoxLayout.Y_AXIS));
        panelOperaciones.setBackground(Estilo.FONDO);
        agregarSeccion(panelOperaciones, new RegistroAlumnoCursoVista(colegio), 330);
        agregarSeccion(panelOperaciones, new AsignacionProfesorCursoVista(colegio), 210);
        agregarSeccion(panelOperaciones, new RegistroNotasVista(colegio), 330);

        JScrollPane scroll = new JScrollPane(panelOperaciones);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInferior.setBackground(Estilo.FONDO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);
        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new InicioVista(colegio));
        });
    }

    // Agrega un panel con una altura fija y una línea que lo separa del siguiente.
    private void agregarSeccion(JPanel contenedor, JPanel seccion, int altura) {
        seccion.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Estilo.NEUTRO),
                seccion.getBorder()));
        seccion.setPreferredSize(new Dimension(600, altura));
        seccion.setMinimumSize(new Dimension(300, altura));
        seccion.setMaximumSize(new Dimension(Integer.MAX_VALUE, altura));
        contenedor.add(seccion);
    }
}
