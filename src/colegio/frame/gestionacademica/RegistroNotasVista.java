package colegio.frame.gestionacademica;

import colegio.frame.Estilo;
import colegio.gestion.Colegio;
import colegio.modelo.Alumno;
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

// Panel para registrar y consultar las notas de los alumnos.
public class RegistroNotasVista extends JPanel {

    private final Colegio colegio;
    private final JComboBox<String> comboAlumnos;
    private final JTextField txtNota;
    private final JButton btnRegistrar;
    private final JLabel lblPromedio;
    private final JLabel lblEstado;
    private final DefaultTableModel modeloNotas;
    private final JTable tablaNotas;

    public RegistroNotasVista(Colegio colegio) {
        this.colegio = colegio;
        setLayout(new BorderLayout(6, 6));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel titulo = new JLabel("Registro y consulta de notas");
        titulo.setFont(Estilo.FUENTE_TITULO);
        titulo.setForeground(Estilo.TITULO);

        comboAlumnos = new JComboBox<>();
        comboAlumnos.setFont(Estilo.FUENTE_TEXTO);
        txtNota = new JTextField(5);
        txtNota.setFont(Estilo.FUENTE_TEXTO);
        lblPromedio = Estilo.crearEtiqueta("Promedio: Sin notas");
        lblEstado = Estilo.crearEtiqueta(" ");

        JPanel panelCampos = new JPanel(new GridLayout(2, 2, 8, 8));
        panelCampos.setBackground(Estilo.FONDO);
        panelCampos.add(Estilo.crearEtiqueta("Alumno:"));
        panelCampos.add(comboAlumnos);
        panelCampos.add(Estilo.crearEtiqueta("Nota (1,0 a 7,0):"));
        panelCampos.add(txtNota);

        // Los campos van arriba con su altura normal, sin estirarse hasta abajo.
        JPanel panelFormulario = new JPanel(new BorderLayout());
        panelFormulario.setBackground(Estilo.FONDO);
        panelFormulario.add(panelCampos, BorderLayout.NORTH);

        modeloNotas = new DefaultTableModel(new String[]{"N°", "Nota"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tablaNotas = new JTable(modeloNotas);
        tablaNotas.setFont(Estilo.FUENTE_TEXTO);
        tablaNotas.setRowHeight(22);

        btnRegistrar = Estilo.crearBoton("Registrar nota", Estilo.EXITO);
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 2));
        panelBotones.setBackground(Estilo.FONDO);
        panelBotones.add(btnRegistrar);

        JPanel panelInferior = new JPanel(new GridLayout(3, 1, 2, 2));
        panelInferior.setBackground(Estilo.FONDO);
        panelInferior.add(panelBotones);
        panelInferior.add(lblPromedio);
        panelInferior.add(lblEstado);

        add(titulo, BorderLayout.NORTH);
        add(panelFormulario, BorderLayout.WEST);
        add(new JScrollPane(tablaNotas), BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        comboAlumnos.addActionListener((ActionEvent e) -> {
            actualizarNotas();
        });

        // Presionar Enter en el campo de nota equivale a pulsar Registrar nota.
        txtNota.addActionListener((ActionEvent e) -> {
            btnRegistrar.doClick();
        });

        btnRegistrar.addActionListener((ActionEvent e) -> {
            registrarNota();
        });
        cargarAlumnos();
    }

    private void cargarAlumnos() {
        // Se recuerda el alumno elegido para no volver siempre al primero.
        Object alumnoAnterior = comboAlumnos.getSelectedItem();
        comboAlumnos.removeAllItems();
        ArrayList<Alumno> alumnos = colegio.getAlumnos();
        for (Alumno alumno : alumnos) {
            comboAlumnos.addItem(alumno.obtenerId() + " - "
                    + alumno.getNombre() + " " + alumno.getApellido());
        }
        if (alumnoAnterior != null) {
            comboAlumnos.setSelectedItem(alumnoAnterior);
        }
        boolean hayAlumnos = comboAlumnos.getItemCount() > 0;
        comboAlumnos.setEnabled(hayAlumnos);
        txtNota.setEnabled(hayAlumnos);
        btnRegistrar.setEnabled(hayAlumnos);
        if (!hayAlumnos) {
            lblEstado.setText("No hay alumnos registrados.");
        } else {
            lblEstado.setText(" ");
        }
        actualizarNotas();
    }

    private String obtenerAlumnoId() {
        Object seleccion = comboAlumnos.getSelectedItem();
        if (seleccion == null) {
            return null;
        }
        String texto = seleccion.toString();
        int separador = texto.indexOf(" - ");
        if (separador < 0) {
            return null;
        }
        return texto.substring(0, separador);
    }

    private void actualizarNotas() {
        modeloNotas.setRowCount(0);
        String alumnoId = obtenerAlumnoId();
        if (alumnoId == null) {
            lblPromedio.setText("Promedio: Sin notas");
            return;
        }
        Alumno alumno = colegio.buscarAlumnoPorId(alumnoId);
        if (alumno == null) {
            lblPromedio.setText("Promedio: Sin notas");
            return;
        }
        ArrayList<Double> notas = alumno.getNotas();
        if (notas.isEmpty()) {
            lblPromedio.setText("Promedio: Sin notas");
            lblEstado.setText("Este alumno todavía no tiene notas.");
            return;
        }
        for (int i = 0; i < notas.size(); i++) {
            modeloNotas.addRow(new Object[]{i + 1, notas.get(i)});
        }
        lblPromedio.setText(String.format("Promedio: %.2f", alumno.getPromedioNotas()));
        lblEstado.setText(" ");
    }

    private void registrarNota() {
        String alumnoId = obtenerAlumnoId();
        if (alumnoId == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un alumno.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String textoNota = txtNota.getText().trim().replace(',', '.');
        if (textoNota.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe una nota.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        double nota;
        try {
            nota = Double.parseDouble(textoNota);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La nota debe ser un número válido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!Double.isFinite(nota) || nota < 1.0 || nota > 7.0) {
            JOptionPane.showMessageDialog(this, "La nota debe estar entre 1,0 y 7,0.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Alumno alumno = colegio.buscarAlumnoPorId(alumnoId);
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Registrar la nota " + nota + " para " + alumno.getNombre()
                + " " + alumno.getApellido() + "?",
                "Confirmar nota", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            colegio.registrarNota(alumnoId, nota);
            txtNota.setText("");
            actualizarNotas();
            JOptionPane.showMessageDialog(this, "Nota registrada correctamente.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
