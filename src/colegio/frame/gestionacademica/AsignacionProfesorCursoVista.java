package colegio.frame.gestionacademica;

import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Curso;
import colegio.modelo.Profesor;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

// Panel para asignar profesores a cursos que no tienen uno.
public class AsignacionProfesorCursoVista extends JPanel {

    private final Colegio colegio;
    private final JComboBox<String> comboProfesores;
    private final JComboBox<String> comboCursos;
    private final JLabel lblEstado;
    private final JButton btnAsignar;

    public AsignacionProfesorCursoVista(Colegio colegio) {
        this.colegio = colegio;
        setLayout(new BorderLayout(8, 8));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel titulo = new JLabel("Asignación de profesores a cursos");
        titulo.setFont(Estilo.FUENTE_TITULO);
        titulo.setForeground(Estilo.TITULO);

        comboProfesores = new JComboBox<>(); //Lista desplegable con profesores
        comboCursos = new JComboBox<>(); //Lista desplegable con cursos
        comboProfesores.setFont(Estilo.FUENTE_TEXTO);
        comboCursos.setFont(Estilo.FUENTE_TEXTO);

        JPanel panelFormulario = new JPanel(new GridLayout(2, 2, 8, 8)); //Cuadrícula exacta de filas y columnas.
        panelFormulario.setBackground(Estilo.FONDO);
        panelFormulario.add(Estilo.crearEtiqueta("Profesor"));
        panelFormulario.add(comboProfesores);
        panelFormulario.add(Estilo.crearEtiqueta("Curso sin profesor"));
        panelFormulario.add(comboCursos);

        btnAsignar = Estilo.crearBoton("Asignar profesor", Estilo.PRIMARIO);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        panelBotones.setBackground(Estilo.FONDO);
        panelBotones.add(btnAsignar);

        lblEstado = Estilo.crearEtiqueta("Selecciona un profesor y un curso sin asignación.");

        JPanel panelSuperior = new JPanel(new BorderLayout(5, 5));
        panelSuperior.setBackground(Estilo.FONDO);
        panelSuperior.add(titulo, BorderLayout.NORTH);
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);

        btnAsignar.addActionListener((ActionEvent e) -> {
            asignarProfesor();
        });

        actualizarListas(); //Se actualiza lista para solo ver los cursos que aún no tienen profesor asignado, los que ya tienen uno no se mostrarán
    }

    private void actualizarListas() {
        // Se recuerda el profesor elegido para no volver siempre al primero.
        Object profesorAnterior = comboProfesores.getSelectedItem();
        comboProfesores.removeAllItems();
        comboCursos.removeAllItems();

        ArrayList<Profesor> profesores = colegio.getProfesores();
        for (Profesor profesor : profesores) {
            String opcion = profesor.obtenerId() + " - " + profesor.getNombre() + " " + profesor.getApellido();
            comboProfesores.addItem(opcion);
        }

        if (profesorAnterior != null) {
            comboProfesores.setSelectedItem(profesorAnterior);
        }

        ArrayList<Curso> cursos = colegio.getCursos();
        for (Curso curso : cursos) {
            if (curso.getProfesor() == null) { //Si el curso no tiene profesor, aparecerá en la lista
                String opcion = curso.obtenerId() + " - " + curso.getNombre();
                comboCursos.addItem(opcion);
            }
        }

        boolean hayProfesores = comboProfesores.getItemCount() > 0; //Si hay profesores
        boolean hayCursos = comboCursos.getItemCount() > 0; //Si hay cursos sin profesores
        boolean puedeAsignar = hayProfesores && hayCursos;
        comboProfesores.setEnabled(puedeAsignar);
        comboCursos.setEnabled(puedeAsignar);
        btnAsignar.setEnabled(puedeAsignar);

        if (!hayProfesores && !hayCursos) {
            lblEstado.setText("No hay profesores ni cursos sin asignar disponibles.");
        } else if (!hayProfesores) {
            lblEstado.setText("No hay profesores disponibles para asignar.");
        } else if (!hayCursos) {
            lblEstado.setText("No hay cursos sin profesor asignado.");
        } else {
            lblEstado.setText("Selecciona un profesor y un curso sin asignación.");
        }

        revalidate();
        repaint();
    }

    private void asignarProfesor() {
        String opcionProfesor = (String) comboProfesores.getSelectedItem();
        String opcionCurso = (String) comboCursos.getSelectedItem();

        if (opcionProfesor == null || opcionCurso == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un profesor y un curso disponible.",
                    "Asignación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String profesorId = extraerId(opcionProfesor);
        String cursoId = extraerId(opcionCurso);
        String profesorNombre = extraerNombre(opcionProfesor);
        String cursoNombre = extraerNombre(opcionCurso);

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Confirmas asignar al profesor " + profesorNombre
                + " al curso " + cursoNombre + "?",
                "Confirmar asignación", JOptionPane.YES_NO_OPTION);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            colegio.asignarProfesorACurso(profesorId, cursoId);
            JOptionPane.showMessageDialog(this,
                    profesorNombre + " fue asignado correctamente a " + cursoNombre + ".",
                    "Asignación exitosa", JOptionPane.INFORMATION_MESSAGE);
            actualizarListas();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo asignar el profesor: " + ex.getMessage(),
                    "Error de asignación", JOptionPane.ERROR_MESSAGE);
            actualizarListas();
        }
    }

    private String extraerId(String opcion) {
        int separador = opcion.indexOf(" - ");
        if (separador == -1) {
            return "";
        }
        return opcion.substring(0, separador).trim();
    }

    private String extraerNombre(String opcion) {
        int separador = opcion.indexOf(" - ");
        if (separador == -1) {
            return opcion;
        }
        return opcion.substring(separador + 3).trim();
    }
}
