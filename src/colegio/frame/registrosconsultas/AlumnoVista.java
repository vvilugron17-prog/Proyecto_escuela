package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Alumno;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class AlumnoVista extends BaseFrame {

    private DefaultTableModel modeloAlumnos;
    private JTable tabla;
    private JTextField txtNombre;
    private JTextField txtApellido;

    public AlumnoVista(Colegio colegio) {
        super("Gestion escolar - Alumnos", colegio);
        construirVista();
        actualizarTabla();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Alumnos"), BorderLayout.NORTH);

        String[] columnas = {"ID", "Nombre", "Apellido", "Cantidad de notas", "Promedio"};
        modeloAlumnos = crearModelo(columnas);
        
        //TAREA 1. Aqui creamos la tabla. La logica interna esta en BaseFrame
        tabla = crearTabla(modeloAlumnos);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelFormulario = crearPanelFormulario();
        panelFormulario.setLayout(new GridLayout(2, 4, 5, 5));

        txtNombre = crearCampoTexto(10);
        txtApellido = crearCampoTexto(10);
        JButton btnRegistrar = crearBoton("Registrar alumno", Estilo.EXITO);
        JButton btnEliminar = crearBoton("Eliminar", Estilo.PELIGRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelFormulario.add(crearEtiqueta("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(crearEtiqueta("Apellido:"));
        panelFormulario.add(txtApellido);
        panelFormulario.add(btnRegistrar);
        panelFormulario.add(btnEliminar);
        panelFormulario.add(btnVolver);
        add(panelFormulario, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(e -> registrarAlumno());
        btnEliminar.addActionListener(e -> eliminarAlumnoSeleccionado());
        btnVolver.addActionListener(e -> cambiarVentana(new RegistrosConsultasVista(colegio)));
    }
    

    private void registrarAlumno() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            mostrarError("Completa el nombre y el apellido.");
            return;
        }

        try {
            Alumno alumno = new Alumno(nombre, apellido);
            colegio.agregarAlumno(alumno);
            String mensaje = "Alumno registrado. ID: " + alumno.obtenerId();
            txtNombre.setText("");
            txtApellido.setText("");
            actualizarTabla();
            JOptionPane.showMessageDialog(this, mensaje);
        } catch (RuntimeException ex) {
            mostrarError(ex.getMessage());
        }
    }

    
    // TAREA 2. Aqui eliminamos la fila
    private void eliminarAlumnoSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarError("Selecciona un alumno de la tabla para eliminarlo.");
            return;
        }
        String idAlumno = modeloAlumnos.getValueAt(fila, 0).toString();
        String nombre = modeloAlumnos.getValueAt(fila, 1).toString();
        String apellido = modeloAlumnos.getValueAt(fila, 2).toString();

        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Estas seguro que quieres eliminar a este alumno: " + idAlumno + " " + nombre + " " + apellido + "?",
            "Confirmar eliminacion",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            colegio.eliminarAlumno(idAlumno);
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Se a eliminado a " + nombre + " " + apellido);
        } catch (RuntimeException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void actualizarTabla() {
        modeloAlumnos.setRowCount(0);
        for (Alumno alumno : colegio.getAlumnos()) {
            String promedio;
            if (alumno.getNotas().isEmpty()){
                promedio = "Sin notas";
            } 
            else{
            promedio = String.format("%.2f", alumno.getPromedioNotas());
            }
            modeloAlumnos.addRow(new Object[]{
                alumno.obtenerId(),
                alumno.getNombre(),
                alumno.getApellido(),
                alumno.getNotas().size(),
                promedio
            });
        }
    }


    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "No se pudo completar", JOptionPane.ERROR_MESSAGE);
    }
}