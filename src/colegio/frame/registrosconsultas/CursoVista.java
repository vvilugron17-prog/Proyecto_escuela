package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Arte;
import colegio.modelo.Ciencia;
import colegio.modelo.Curso;
import colegio.modelo.Matematica;
import colegio.modelo.Profesor;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

// Ventana para registrar, buscar y eliminar cursos.
public class CursoVista extends BaseFrame {

    private DefaultTableModel modeloCursos;
    private JTable tabla;
    private JComboBox<String> cmbTipo;
    private JTextField txtNombre;
    private JTextField txtHoras;
    private JTextField txtCupo;
    private JTextField txtEvaluaciones;
    private JTextField txtTareas;
    private JTextField txtBuscarId;
    private JLabel lblResultados;

    public CursoVista(Colegio colegio) {
        super("Gestión escolar - Cursos", colegio);
        construirVista();
        actualizarTabla();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Cursos"), BorderLayout.NORTH);

        String[] columnas = {
            "ID", "Nombre", "Tipo", "Horas semanales", "Nivel",
            "Cupo máximo", "Alumnos inscritos", "Profesor asignado",
            "Evaluaciones", "Tareas"
        };
        modeloCursos = crearModelo(columnas);

        tabla = crearTabla(modeloCursos);
        tabla.setAutoCreateRowSorter(true);

        txtBuscarId = crearCampoTexto(12);
        lblResultados = crearEtiqueta(" ");
        JButton btnBuscar = crearBoton("Buscar", Estilo.PRIMARIO);
        JButton btnMostrarTodos = crearBoton("Mostrar todos", Estilo.NEUTRO);

        JPanel panelCentral = new JPanel(new BorderLayout(5, 5));
        panelCentral.setBackground(Estilo.FONDO);
        panelCentral.add(crearPanelBusqueda(txtBuscarId, btnBuscar, btnMostrarTodos,
                lblResultados, "CUR-1"), BorderLayout.NORTH);
        panelCentral.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelCentral, BorderLayout.CENTER);

        JPanel panelFormulario = new JPanel(new GridLayout(4, 4, 5, 5));
        panelFormulario.setBackground(Estilo.FONDO);
        cmbTipo = new JComboBox<>(new String[]{"Matemática", "Ciencia", "Arte"});
        txtNombre = crearCampoTexto(10);
        txtHoras = crearCampoTexto(5);
        txtCupo = crearCampoTexto(5);
        txtEvaluaciones = crearCampoTexto(5);
        txtTareas = crearCampoTexto(5);

        JButton btnRegistrar = crearBoton("Registrar curso", Estilo.EXITO);
        JButton btnEliminar = crearBoton("Eliminar seleccionado", Estilo.PELIGRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);
        btnEliminar.setToolTipText("Selecciona un curso de la tabla para eliminarlo");
        habilitarBotonConSeleccion(tabla, btnEliminar);

        panelFormulario.add(crearEtiqueta("Tipo de curso:"));
        panelFormulario.add(cmbTipo);
        panelFormulario.add(crearEtiqueta("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(crearEtiqueta("Horas semanales:"));
        panelFormulario.add(txtHoras);
        panelFormulario.add(crearEtiqueta("Cupo máximo:"));
        panelFormulario.add(txtCupo);
        panelFormulario.add(crearEtiqueta("Cantidad de evaluaciones:"));
        panelFormulario.add(txtEvaluaciones);
        panelFormulario.add(crearEtiqueta("Cantidad de tareas:"));
        panelFormulario.add(txtTareas);
        panelFormulario.add(btnRegistrar);
        panelFormulario.add(btnEliminar);
        panelFormulario.add(btnVolver);
        add(panelFormulario, BorderLayout.SOUTH);

        btnRegistrar.addActionListener((ActionEvent e) -> {
            registrarCurso();
        });

        btnEliminar.addActionListener((ActionEvent e) -> {
            eliminarCursoSeleccionado();
        });

        btnBuscar.addActionListener((ActionEvent e) -> {
            buscarCurso();
        });

        btnMostrarTodos.addActionListener((ActionEvent e) -> {
            txtBuscarId.setText("");
            actualizarTabla();
        });

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new RegistrosConsultasVista(colegio));
        });
    }

    private void registrarCurso() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrarErrorComun("Ingresa el nombre del curso.");
            txtNombre.requestFocus();
            return;
        }

        Integer horas = leerEntero(txtHoras, "Horas semanales");
        Integer cupo = leerEntero(txtCupo, "Cupo máximo");
        Integer evaluaciones = leerEntero(txtEvaluaciones, "Cantidad de evaluaciones");
        Integer tareas = leerEntero(txtTareas, "Cantidad de tareas");
        if (horas == null || cupo == null || evaluaciones == null || tareas == null) {
            return;
        }

        if (horas <= 0 || cupo <= 0) {
            mostrarErrorComun("Las horas semanales y el cupo deben ser mayores que cero.");
            return;
        }
        if (evaluaciones < 0 || tareas < 0) {
            mostrarErrorComun("Las evaluaciones y tareas no pueden ser negativas.");
            return;
        }

        String tipo = (String) cmbTipo.getSelectedItem();
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Confirmas el registro del curso?\n\n"
                + "Tipo: " + tipo + "\nNombre: " + nombre
                + "\nHoras: " + horas + "\nCupo: " + cupo,
                "Confirmar registro", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        // El curso se crea después de confirmar para no gastar un ID si se cancela.
        try {
            Curso curso;
            if ("Matemática".equals(tipo)) {
                curso = new Matematica(nombre, horas, cupo, evaluaciones, tareas);
            } else if ("Ciencia".equals(tipo)) {
                curso = new Ciencia(nombre, horas, cupo, evaluaciones, tareas);
            } else {
                curso = new Arte(nombre, horas, cupo, evaluaciones, tareas);
            }
            colegio.agregarCurso(curso);
            JOptionPane.showMessageDialog(this,
                    "Curso registrado correctamente. ID generado: " + curso.obtenerId(),
                    "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            actualizarTabla();
        } catch (RuntimeException e) {
            mostrarErrorComun("No se pudo registrar el curso: " + e.getMessage());
        }
    }

    // Lee un número entero de un campo. Si no es válido avisa cuál campo corregir y devuelve null.
    private Integer leerEntero(JTextField campo, String nombreCampo) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            mostrarErrorComun("El campo \"" + nombreCampo + "\" debe ser un número entero.");
            campo.requestFocus();
            return null;
        }
    }

    private void buscarCurso() {
        String id = obtenerIdBusqueda(txtBuscarId, "curso");
        if (id == null) {
            return;
        }

        Curso curso = colegio.buscarCursoPorId(id);
        if (prepararBusqueda(modeloCursos, "curso", id, curso != null)) {
            agregarFilaCurso(curso);
        }
        mostrarCantidad(lblResultados, modeloCursos, "cursos");
    }

    private void actualizarTabla() {
        limpiarTabla(modeloCursos);
        for (Curso curso : colegio.getCursos()) {
            agregarFilaCurso(curso);
        }
        mostrarCantidad(lblResultados, modeloCursos, "cursos");
    }

    private void agregarFilaCurso(Curso curso) {
        Profesor profesor = curso.getProfesor();
        String nombreProfesor = "Sin asignar";
        if (profesor != null) {
            nombreProfesor = profesor.getNombre() + " " + profesor.getApellido();
        }

        Object[] fila = {
            curso.obtenerId(),
            curso.getNombre(),
            curso.obtenerClasificacionCurso(),
            curso.getHorasSemanales(),
            curso.getNivelCurso(),
            curso.getCupoMaximo(),
            curso.getAlumnos().size(),
            nombreProfesor,
            curso.getCantidadEvaluaciones(),
            curso.getCantidadTareas()
        };
        modeloCursos.addRow(fila);
    }

    private void eliminarCursoSeleccionado() {
        String id = confirmarEliminacionSeleccionada(
                tabla, modeloCursos, "curso", false, null);
        if (id == null) {
            return;
        }

        try {
            colegio.eliminarCurso(id);
            actualizarTabla();
            mostrarEliminacionExitosa("curso", id, null);
        } catch (RuntimeException ex) {
            actualizarTabla();
            mostrarErrorEliminacion("curso", ex);
        }
    }

    private void limpiarFormulario() {
        cmbTipo.setSelectedIndex(0);
        txtNombre.setText("");
        txtHoras.setText("");
        txtCupo.setText("");
        txtEvaluaciones.setText("");
        txtTareas.setText("");
        txtNombre.requestFocus();
    }

}
