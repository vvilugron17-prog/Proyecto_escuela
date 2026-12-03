package colegio.frame.gestionacademica;

import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Alumno;
import colegio.modelo.Curso;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;

// Panel para inscribir alumnos en cursos y consultar sus inscripciones.
public class RegistroAlumnoCursoVista extends JPanel {

    private final Colegio colegio;
    private final JComboBox<String> comboAlumnos;
    private final JComboBox<String> comboCursos;
    private final DefaultTableModel modeloCursos;
    private final JLabel lblEstadoInscripcion;
    private final JLabel lblEstadoCursos;
    private final JButton btnInscribir;

    public RegistroAlumnoCursoVista(Colegio colegio) {
        this.colegio = colegio;
        setLayout(new BorderLayout(10, 10));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel titulo = new JLabel("Inscripción de alumnos en cursos");
        titulo.setFont(Estilo.FUENTE_TITULO);
        titulo.setForeground(Estilo.TITULO);

        comboAlumnos = new JComboBox<>();
        comboCursos = new JComboBox<>();
        comboAlumnos.setFont(Estilo.FUENTE_TEXTO);
        comboCursos.setFont(Estilo.FUENTE_TEXTO);

        JPanel panelFormulario = new JPanel(new GridLayout(2, 2, 8, 8));
        panelFormulario.setBackground(Estilo.FONDO);
        panelFormulario.add(Estilo.crearEtiqueta("Alumno"));
        panelFormulario.add(comboAlumnos);
        panelFormulario.add(Estilo.crearEtiqueta("Curso"));
        panelFormulario.add(comboCursos);

        btnInscribir = Estilo.crearBoton("Inscribir", Estilo.PRIMARIO);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        panelBotones.setBackground(Estilo.FONDO);
        panelBotones.add(btnInscribir);

        lblEstadoInscripcion = Estilo.crearEtiqueta("Selecciona un alumno y un curso para inscribir.");

        JPanel panelEncabezado = new JPanel(new BorderLayout(5, 5));
        panelEncabezado.setBackground(Estilo.FONDO);
        panelEncabezado.add(titulo, BorderLayout.NORTH);
        panelEncabezado.add(lblEstadoInscripcion, BorderLayout.SOUTH);

        JPanel panelSuperior = new JPanel(new BorderLayout(5, 5));
        panelSuperior.setBackground(Estilo.FONDO);
        panelSuperior.add(panelEncabezado, BorderLayout.NORTH);
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);
        add(panelSuperior, BorderLayout.NORTH);

        lblEstadoCursos = Estilo.crearEtiqueta("Selecciona un alumno para consultar sus cursos.");
        modeloCursos = new DefaultTableModel(new String[]{"ID del curso", "Nombre del curso"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        JTable tablaCursos = new JTable(modeloCursos);
        tablaCursos.setFont(Estilo.FUENTE_TEXTO);
        tablaCursos.setRowHeight(24);
        tablaCursos.setBackground(Color.WHITE);
        tablaCursos.setSelectionBackground(Estilo.SELECCION);
        tablaCursos.setSelectionForeground(Estilo.TITULO);
        tablaCursos.getTableHeader().setFont(Estilo.FUENTE_TEXTO);
        tablaCursos.getTableHeader().setBackground(Estilo.PRIMARIO);
        tablaCursos.getTableHeader().setForeground(Color.WHITE);

        JPanel panelConsulta = new JPanel(new BorderLayout(5, 5));
        panelConsulta.setBackground(Estilo.FONDO);
        panelConsulta.add(lblEstadoCursos, BorderLayout.NORTH);
        panelConsulta.add(new JScrollPane(tablaCursos), BorderLayout.CENTER);
        add(panelConsulta, BorderLayout.CENTER);

        comboAlumnos.addActionListener((ActionEvent e) -> {
            actualizarTablaCursosAlumno();
        });

        btnInscribir.addActionListener((ActionEvent e) -> {
            inscribirAlumno();
        });

        actualizarListas();
    }

    private void actualizarListas() {
      
        Object alumnoAnterior = comboAlumnos.getSelectedItem();
        comboAlumnos.removeAllItems();
        comboCursos.removeAllItems();

        ArrayList<Alumno> alumnos = colegio.getAlumnos();
        for (Alumno alumno : alumnos) {
            String opcion = alumno.obtenerId() + " - "
                    + alumno.getNombre() + " " + alumno.getApellido();
            comboAlumnos.addItem(opcion);
        }
        if (alumnoAnterior != null) {
            comboAlumnos.setSelectedItem(alumnoAnterior);
        }

        ArrayList<Curso> cursos = colegio.getCursos();
        for (Curso curso : cursos) {
            String opcion = curso.obtenerId() + " - " + curso.getNombre();
            comboCursos.addItem(opcion);
        }

        boolean hayAlumnos = comboAlumnos.getItemCount() > 0;
        boolean hayCursos = comboCursos.getItemCount() > 0;
        comboAlumnos.setEnabled(hayAlumnos);
        comboCursos.setEnabled(hayCursos);
        btnInscribir.setEnabled(hayAlumnos && hayCursos);

        if (!hayAlumnos && !hayCursos) {
            lblEstadoInscripcion.setText("No hay alumnos ni cursos disponibles para inscribir.");
        } else if (!hayAlumnos) {
            lblEstadoInscripcion.setText("No hay alumnos disponibles para inscribir.");
        } else if (!hayCursos) {
            lblEstadoInscripcion.setText("No hay cursos disponibles para inscribir.");
        } else {
            lblEstadoInscripcion.setText("Selecciona un alumno y un curso para inscribir.");
        }

        actualizarTablaCursosAlumno();
        revalidate();
        repaint();
    }

    private void inscribirAlumno() {
        String opcionAlumno = (String) comboAlumnos.getSelectedItem();
        String opcionCurso = (String) comboCursos.getSelectedItem();

        if (opcionAlumno == null || opcionCurso == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un alumno y un curso.",
                    "Inscripción", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String alumnoId = extraerId(opcionAlumno);
        String cursoId = extraerId(opcionCurso);
        String alumnoNombre = extraerNombre(opcionAlumno);
        String cursoNombre = extraerNombre(opcionCurso);

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Confirmas la inscripción de " + alumnoNombre
                + " en el curso " + cursoNombre + "?",
                "Confirmar inscripción", JOptionPane.YES_NO_OPTION);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            colegio.inscribirAlumnoEnCurso(alumnoId, cursoId);
            JOptionPane.showMessageDialog(this,
                    alumnoNombre + " fue inscrito correctamente en " + cursoNombre + ".",
                    "Inscripción exitosa", JOptionPane.INFORMATION_MESSAGE);
            actualizarTablaCursosAlumno();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo realizar la inscripción: " + ex.getMessage(),
                    "Error de inscripción", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarTablaCursosAlumno() {
        modeloCursos.setRowCount(0);
        String opcionAlumno = (String) comboAlumnos.getSelectedItem();

        if (opcionAlumno == null) {
            if (comboAlumnos.getItemCount() == 0) {
                lblEstadoCursos.setText("No hay alumnos disponibles para consultar.");
            }
            return;
        }

        String alumnoId = extraerId(opcionAlumno);
        ArrayList<Curso> cursosAlumno = colegio.obtenerCursosAlumno(alumnoId);

        if (cursosAlumno.isEmpty()) {
            lblEstadoCursos.setText("El alumno seleccionado no tiene cursos inscritos.");
            return;
        }

        lblEstadoCursos.setText("Cursos inscritos por " + extraerNombre(opcionAlumno) + ":");
        for (Curso curso : cursosAlumno) {
            modeloCursos.addRow(new Object[]{curso.obtenerId(), curso.getNombre()});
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
