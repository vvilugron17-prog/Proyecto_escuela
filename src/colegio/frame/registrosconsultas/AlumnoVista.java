package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Alumno;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

// Ventana para registrar, buscar y eliminar alumnos.
public class AlumnoVista extends BaseFrame {

    private DefaultTableModel modeloAlumnos;
    private JTable tabla;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtNacionalidad;
    private JTextField txtBuscarId;
    private JLabel lblResultados;
    private JRadioButton rbM;
    private JRadioButton rbF;
    private JRadioButton rbO;

    public AlumnoVista(Colegio colegio) {
        super("Gestión escolar - Alumnos", colegio);
        construirVista();
        actualizarTabla();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Alumnos"), BorderLayout.NORTH);

        String[] columnas = {
            "ID", "Nombre", "Apellido", "Género", "Nacionalidad",
            "Cantidad de notas", "Promedio"
        };
        modeloAlumnos = crearModelo(columnas);

        tabla = crearTabla(modeloAlumnos);
        tabla.setAutoCreateRowSorter(true);

        txtBuscarId = crearCampoTexto(12);
        lblResultados = crearEtiqueta(" ");
        JButton btnBuscar = crearBoton("Buscar", Estilo.PRIMARIO);
        JButton btnMostrarTodos = crearBoton("Mostrar todos", Estilo.NEUTRO);

        JPanel panelCentral = new JPanel(new BorderLayout(5, 5));
        panelCentral.setBackground(Estilo.FONDO);
        panelCentral.add(crearPanelBusqueda(txtBuscarId, btnBuscar, btnMostrarTodos,
                lblResultados, "A1"), BorderLayout.NORTH);
        panelCentral.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelCentral, BorderLayout.CENTER);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 4, 5, 5));
        panelFormulario.setBackground(Estilo.FONDO);

        txtNombre = crearCampoTexto(10);
        txtApellido = crearCampoTexto(10);
        txtNacionalidad = crearCampoTexto(10);

        rbM = new JRadioButton("M");
        rbF = new JRadioButton("F");
        rbO = new JRadioButton("O");

        JButton btnRegistrar = crearBoton("Registrar alumno", Estilo.EXITO);
        JButton btnEliminar = crearBoton("Eliminar seleccionado", Estilo.PELIGRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);
        btnEliminar.setToolTipText("Selecciona un alumno de la tabla para eliminarlo");
        habilitarBotonConSeleccion(tabla, btnEliminar);

        panelFormulario.add(crearEtiqueta("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(crearEtiqueta("Apellido:"));
        panelFormulario.add(txtApellido);
        panelFormulario.add(crearEtiqueta("Nacionalidad:"));
        panelFormulario.add(txtNacionalidad);
        panelFormulario.add(crearEtiqueta("Género (M / F / O):"));
        panelFormulario.add(crearPanelGenero(rbM, rbF, rbO));
        panelFormulario.add(btnRegistrar);
        panelFormulario.add(btnEliminar);
        panelFormulario.add(btnVolver);

        add(panelFormulario, BorderLayout.SOUTH);

        btnRegistrar.addActionListener((ActionEvent e) -> {
            registrarAlumno();
        });

        btnEliminar.addActionListener((ActionEvent e) -> {
            eliminarAlumnoSeleccionado();
        });

        btnBuscar.addActionListener((ActionEvent e) -> {
            buscarAlumno();
        });

        btnMostrarTodos.addActionListener((ActionEvent e) -> {
            txtBuscarId.setText("");
            actualizarTabla();
        });

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new RegistrosConsultasVista(colegio));
        });
    }

    private void registrarAlumno() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String nacionalidad = txtNacionalidad.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || nacionalidad.isEmpty()) {
            mostrarErrorComun("Completa nombre, apellido y nacionalidad.");
            return;
        }

        String genero = obtenerGenero(rbF, rbO);
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Confirmas el registro de este alumno?\n\n"
                + "Nombre: " + nombre + " " + apellido + "\n"
                + "Género: " + genero + "\n"
                + "Nacionalidad: " + nacionalidad,
                "Confirmar registro",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            Alumno alumno = new Alumno(nombre, apellido, genero, nacionalidad);
            colegio.agregarAlumno(alumno);

            String mensaje = "Alumno registrado correctamente. ID generado: "
                    + alumno.obtenerId();
            limpiarFormulario();
            actualizarTabla();
            JOptionPane.showMessageDialog(this, mensaje, "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (RuntimeException ex) {
            mostrarErrorComun(ex.getMessage());
        }
    }

    private void eliminarAlumnoSeleccionado() {
        String consecuencia = "También se quitarán sus inscripciones a los cursos.";
        String resultado = "Sus inscripciones a los cursos fueron eliminadas.";
        String id = confirmarEliminacionSeleccionada(
                tabla, modeloAlumnos, "alumno", true, consecuencia);
        if (id == null) {
            return;
        }

        try {
            colegio.eliminarAlumno(id);
            actualizarTabla();
            mostrarEliminacionExitosa("alumno", id, resultado);
        } catch (RuntimeException ex) {
            actualizarTabla();
            mostrarErrorEliminacion("alumno", ex);
        }
    }

    private void buscarAlumno() {
        String id = obtenerIdBusqueda(txtBuscarId, "alumno");
        if (id == null) {
            return;
        }

        Alumno alumno = colegio.buscarAlumnoPorId(id);
        if (prepararBusqueda(modeloAlumnos, "alumno", id, alumno != null)) {
            agregarFilaAlumno(alumno);
        }
        mostrarCantidad(lblResultados, modeloAlumnos, "alumnos");
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtNacionalidad.setText("");
        rbM.setSelected(true);
        txtNombre.requestFocus();
    }

    private void actualizarTabla() {
        limpiarTabla(modeloAlumnos);
        for (Alumno alumno : colegio.getAlumnos()) {
            agregarFilaAlumno(alumno);
        }
        mostrarCantidad(lblResultados, modeloAlumnos, "alumnos");
    }

    private void agregarFilaAlumno(Alumno alumno) {
        String promedio;
        if (alumno.getNotas().isEmpty()) {
            promedio = "Sin notas";
        } else {
            promedio = String.format("%.2f", alumno.getPromedioNotas());
        }

        modeloAlumnos.addRow(new Object[]{
            alumno.obtenerId(),
            alumno.getNombre(),
            alumno.getApellido(),
            alumno.getGenero(),
            alumno.getNacionalidad(),
            alumno.getNotas().size(),
            promedio
        });
    }

}
