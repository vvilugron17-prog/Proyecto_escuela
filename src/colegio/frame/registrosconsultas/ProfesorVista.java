package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Profesor;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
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

// Ventana para registrar, buscar y eliminar profesores.
public class ProfesorVista extends BaseFrame {

    private DefaultTableModel modeloProfesores;
    private JTable tabla;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtNacionalidad;
    private JTextField txtEspecialidad;
    private JTextField txtBuscarId;
    private JLabel lblResultados;
    private JRadioButton rbM;
    private JRadioButton rbF;
    private JRadioButton rbO;

    public ProfesorVista(Colegio colegio) {
        super("Gestión escolar - Profesores", colegio);
        construirVista();
        actualizarTabla();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Profesores"), BorderLayout.NORTH);

        String[] columnas = {
            "ID", "Nombre", "Apellido", "Género", "Nacionalidad", "Especialidad"
        };
        modeloProfesores = crearModelo(columnas);

        tabla = crearTabla(modeloProfesores);
        tabla.setAutoCreateRowSorter(true);

        txtBuscarId = crearCampoTexto(12);
        lblResultados = crearEtiqueta(" ");
        JButton btnBuscar = crearBoton("Buscar", Estilo.PRIMARIO);
        JButton btnMostrarTodos = crearBoton("Mostrar todos", Estilo.NEUTRO);

        JPanel panelCentral = new JPanel(new BorderLayout(5, 5));
        panelCentral.setBackground(Estilo.FONDO);
        panelCentral.add(crearPanelBusqueda(txtBuscarId, btnBuscar, btnMostrarTodos,
                lblResultados, "P1"), BorderLayout.NORTH);
        panelCentral.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelCentral, BorderLayout.CENTER);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 4, 5, 5));
        panelFormulario.setBackground(Estilo.FONDO);

        txtNombre = crearCampoTexto(10);
        txtApellido = crearCampoTexto(10);
        txtNacionalidad = crearCampoTexto(10);
        txtEspecialidad = crearCampoTexto(10);

        rbM = new JRadioButton("M");
        rbF = new JRadioButton("F");
        rbO = new JRadioButton("O");

        JButton btnRegistrar = crearBoton("Registrar profesor", Estilo.EXITO);
        JButton btnEliminar = crearBoton("Eliminar seleccionado", Estilo.PELIGRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);
        btnEliminar.setToolTipText("Selecciona un profesor de la tabla para eliminarlo");
        habilitarBotonConSeleccion(tabla, btnEliminar);

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelAcciones.setBackground(Estilo.FONDO);
        panelAcciones.add(btnRegistrar);
        panelAcciones.add(btnEliminar);

        JPanel panelVolver = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        panelVolver.setBackground(Estilo.FONDO);
        panelVolver.add(btnVolver);

        panelFormulario.add(crearEtiqueta("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(crearEtiqueta("Apellido:"));
        panelFormulario.add(txtApellido);
        panelFormulario.add(crearEtiqueta("Nacionalidad:"));
        panelFormulario.add(txtNacionalidad);
        panelFormulario.add(crearEtiqueta("Género (M / F / O):"));
        panelFormulario.add(crearPanelGenero(rbM, rbF, rbO));
        panelFormulario.add(crearEtiqueta("Especialidad:"));
        panelFormulario.add(txtEspecialidad);
        panelFormulario.add(panelAcciones);
        panelFormulario.add(panelVolver);

        add(panelFormulario, BorderLayout.SOUTH);

        btnRegistrar.addActionListener((ActionEvent e) -> {
            registrarProfesor();
        });

        btnEliminar.addActionListener((ActionEvent e) -> {
            eliminarProfesorSeleccionado();
        });

        btnBuscar.addActionListener((ActionEvent e) -> {
            buscarProfesor();
        });

        btnMostrarTodos.addActionListener((ActionEvent e) -> {
            txtBuscarId.setText("");
            actualizarTabla();
        });

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new RegistrosConsultasVista(colegio));
        });
    }

    private void registrarProfesor() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String nacionalidad = txtNacionalidad.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty()
                || nacionalidad.isEmpty() || especialidad.isEmpty()) {
            mostrarErrorComun("Completa nombre, apellido, nacionalidad y especialidad.");
            return;
        }

        String genero = obtenerGenero(rbF, rbO);
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Confirmas el registro de este profesor?\n\n"
                + "Nombre: " + nombre + " " + apellido + "\n"
                + "Género: " + genero + "\n"
                + "Nacionalidad: " + nacionalidad + "\n"
                + "Especialidad: " + especialidad,
                "Confirmar registro",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            Profesor profesor = new Profesor(
                    nombre, apellido, genero, nacionalidad, especialidad);
            colegio.agregarProfesor(profesor);

            String mensaje = "Profesor registrado correctamente. ID generado: "
                    + profesor.obtenerId();
            limpiarFormulario();
            actualizarTabla();
            JOptionPane.showMessageDialog(this, mensaje, "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (RuntimeException ex) {
            mostrarErrorComun("No se pudo registrar al profesor: " + ex.getMessage());
        }
    }

    private void buscarProfesor() {
        String id = obtenerIdBusqueda(txtBuscarId, "profesor");
        if (id == null) {
            return;
        }

        Profesor profesor = colegio.buscarProfesorPorId(id);
        if (prepararBusqueda(modeloProfesores, "profesor", id, profesor != null)) {
            agregarFilaProfesor(profesor);
        }
        mostrarCantidad(lblResultados, modeloProfesores, "profesores");
    }

    private void actualizarTabla() {
        limpiarTabla(modeloProfesores);
        for (Profesor profesor : colegio.getProfesores()) {
            agregarFilaProfesor(profesor);
        }
        mostrarCantidad(lblResultados, modeloProfesores, "profesores");
    }

    private void agregarFilaProfesor(Profesor profesor) {
        Object[] fila = {
            profesor.obtenerId(),
            profesor.getNombre(),
            profesor.getApellido(),
            profesor.getGenero(),
            profesor.getNacionalidad(),
            profesor.getEspecialidad()
        };
        modeloProfesores.addRow(fila);
    }

    private void eliminarProfesorSeleccionado() {
        String consecuencia = "Los cursos que tiene asignados quedarán sin profesor.";
        String resultado = "Los cursos asignados quedaron sin profesor.";
        String id = confirmarEliminacionSeleccionada(
                tabla, modeloProfesores, "profesor", true, consecuencia);
        if (id == null) {
            return;
        }

        try {
            colegio.eliminarProfesor(id);
            actualizarTabla();
            mostrarEliminacionExitosa("profesor", id, resultado);
        } catch (RuntimeException ex) {
            actualizarTabla();
            mostrarErrorEliminacion("profesor", ex);
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtNacionalidad.setText("");
        txtEspecialidad.setText("");
        rbM.setSelected(true);
        txtNombre.requestFocus();
    }

}
