package colegio.frame;

import colegio.gestion.Colegio;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public abstract class BaseFrame extends JFrame {

    protected Colegio colegio;

    public BaseFrame(String titulo, Colegio colegio) {
        super(titulo);
        this.colegio = colegio;
        setSize(900, 600);
        setMinimumSize(new Dimension(760, 500));
        getRootPane().setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));//Bordes invisibles
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        getContentPane().setBackground(Estilo.FONDO);
        
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent evento) {
                salirDelSistema(); //Si se selecciona la X de la pestaña, el programa se cerrará
            }
        });
    }

    public abstract void construirVista();

    // Todas las ventanas se muestran igual: primero el estilo y luego la ventana.
    public void mostrar() {
        aplicarEstiloGeneral();
        setVisible(true);
    }

    // Cierra la ventana actual y abre la siguiente en la misma posición y con el mismo tamaño.
    protected void cambiarVentana(BaseFrame siguiente) {
        siguiente.setBounds(getBounds());
        siguiente.setExtendedState(getExtendedState());
        dispose();
        siguiente.mostrar();
    }

    protected void salirDelSistema() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Deseas cerrar el programa? Los datos se guardarán automáticamente.",
                "Salir", JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            boolean guardado = colegio.guardar();
            if (guardado) {
                dispose();
            } else {
                int salir = JOptionPane.showConfirmDialog(this,
                        "No se pudieron guardar los datos. ¿Deseas salir de todas formas?",
                        "Error al guardar", JOptionPane.YES_NO_OPTION,
                        JOptionPane.ERROR_MESSAGE);
                if (salir == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        }
    }

    // Aplica los estilos comunes a los componentes de esta ventana.
    protected void aplicarEstiloGeneral() {
        aplicarEstilo(getContentPane());
    }

    private void aplicarEstilo(Container contenedor) {
        for (Component componente : contenedor.getComponents()) {
            if (componente instanceof JPanel) { //Si es un JPanel
                componente.setBackground(Estilo.FONDO);   
            } 
            else if (componente instanceof JButton) { //Si es un botón
                componente.setFont(Estilo.FUENTE_TEXTO);
                ((JButton) componente).setFocusPainted(false);
            } 
            else if (componente instanceof JTextField) { //Si es un campo de texto vacío
                componente.setFont(Estilo.FUENTE_TEXTO);
                componente.setForeground(Estilo.TEXTO);
                componente.setBackground(Color.WHITE);                
            } 
            else if (componente instanceof JComboBox) { //Si es una lista desplegable
                componente.setFont(Estilo.FUENTE_TEXTO);
                componente.setForeground(Estilo.TEXTO);
                componente.setBackground(Color.WHITE);
            } 
            else if (componente instanceof JRadioButton) { //Si es una opción donde el usuario elije una sola alternativa dentro de un grupo.
                componente.setFont(Estilo.FUENTE_TEXTO);
                componente.setForeground(Estilo.TEXTO);
                componente.setBackground(Estilo.FONDO);
            } 
            else if (componente instanceof JScrollPane) { //Si son barras de desplazamiento verticales u horizontales
                componente.setBackground(Estilo.FONDO);
            } 
            else if (componente instanceof JLabel) { //Si es exto estático
                JLabel etiqueta = (JLabel) componente;
                if (!etiqueta.getFont().isBold() || etiqueta.getFont().getSize() != Estilo.FUENTE_TITULO.getSize()) {
                    etiqueta.setFont(Estilo.FUENTE_TEXTO);
                    etiqueta.setForeground(Estilo.TEXTO);
                }
            } 
             else if (componente instanceof JTable) { //Si es una tabla de datos
                JTable tabla = (JTable) componente;
                tabla.setFont(Estilo.FUENTE_TEXTO);
                tabla.setForeground(Estilo.TEXTO);
                tabla.setBackground(Color.WHITE);
                tabla.setSelectionBackground(Estilo.SELECCION);
                tabla.setSelectionForeground(Estilo.TITULO);
                tabla.setRowHeight(24);
                tabla.getTableHeader().setFont(Estilo.FUENTE_TEXTO);
                tabla.getTableHeader().setBackground(Estilo.PRIMARIO);
                tabla.getTableHeader().setForeground(Color.WHITE);
            }
            if (componente instanceof Container) {
                aplicarEstilo((Container) componente);
            }
        }
    }

    protected JLabel crearTitulo(String texto) {
        JLabel titulo = new JLabel(texto, SwingConstants.CENTER);
        titulo.setFont(Estilo.FUENTE_TITULO);
        titulo.setForeground(Estilo.TITULO);
        return titulo;
    }

    protected JLabel crearEtiqueta(String texto) {
        return Estilo.crearEtiqueta(texto);
    }

    protected JButton crearBoton(String texto, Color color) {
        return Estilo.crearBoton(texto, color);
    }

    protected JTextField crearCampoTexto(int columnas) {
        JTextField campo = new JTextField(columnas);
        campo.setFont(Estilo.FUENTE_TEXTO);
        return campo;
    }

    // Crea un modelo de tabla que no permite editar sus celdas.
    protected DefaultTableModel crearModelo(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    // Obtiene el ID de la fila seleccionada. El ID debe estar en la primera columna.
    protected String obtenerIdSeleccionado(JTable tabla, DefaultTableModel modelo) {
        int filaSeleccionada = tabla.getSelectedRow(); 
        if (filaSeleccionada == -1) {
            return null;
        }
        return modelo.getValueAt(filaSeleccionada, 0).toString();
    }

    // Muestra un mensaje de error con el mismo formato en todas las ventanas.
    protected void mostrarErrorComun(String mensaje) {
        String texto = mensaje;
        if (texto == null || texto.trim().isEmpty()) {
            texto = "Ocurrió un error inesperado.";
        }

        JOptionPane.showMessageDialog(this, texto,
                "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Obtiene el ID escrito en el campo de búsqueda y comprueba que no esté vacío.
    protected String obtenerIdBusqueda(JTextField campo, String tipoRegistro) {
        String id = campo.getText().trim();
        if (id.isEmpty()) {
            mostrarErrorComun("Escribe el ID del " + tipoRegistro + " que deseas buscar.");
            return null;
        }
        return id;
    }

    // Borra las filas de una tabla antes de cargar o buscar datos.
    protected void limpiarTabla(DefaultTableModel modelo) {
        modelo.setRowCount(0);
    }

    // Limpia la tabla y comprueba si la búsqueda encontró un registro.
    protected boolean prepararBusqueda(DefaultTableModel modelo, String tipoRegistro,
            String id, boolean encontrado) {
        limpiarTabla(modelo);
        if (!encontrado) {
            mostrarNoEncontrado(tipoRegistro, id);
            return false;
        }
        return true;
    }

    // Muestra un aviso cuando la búsqueda no encuentra el registro.
    protected void mostrarNoEncontrado(String tipoRegistro, String id) {
        JOptionPane.showMessageDialog(this,
                "No se encontró un " + tipoRegistro + " con el ID " + id + ".",
                "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
    }

    // Obtiene el ID de la fila seleccionada y pide confirmación para eliminarla.
    // Si incluirApellido es true, utiliza las columnas de nombre y apellido.
    protected String confirmarEliminacionSeleccionada(JTable tabla,DefaultTableModel modelo, String tipoRegistro,boolean incluirApellido, String consecuencia) {
        String id = obtenerIdSeleccionado(tabla, modelo);
        if (id == null) {
            mostrarErrorComun("Selecciona un " + tipoRegistro + " de la tabla.");
            return null;
        }

        int fila = tabla.getSelectedRow();
        String nombre = modelo.getValueAt(fila, 1).toString();
        if (incluirApellido) {
            nombre = nombre + " " + modelo.getValueAt(fila, 2).toString();
        }

        if (!confirmarEliminacion(tipoRegistro, nombre, id, consecuencia)) {
            return null;
        }
        return id;
    }

    // Pide confirmación antes de eliminar un alumno, profesor o curso.
    protected boolean confirmarEliminacion(String tipoRegistro, String nombre,
            String id, String consecuencia) {
        String mensaje = "¿Confirmas la eliminación del " + tipoRegistro
                + " " + nombre + " (" + id + ")?";

        if (consecuencia != null && !consecuencia.trim().isEmpty()) {
            mensaje = mensaje + "\n\n" + consecuencia;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, mensaje,
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        return respuesta == JOptionPane.YES_OPTION;
    }

    // Muestra errores producidos al eliminar cualquier tipo de registro.
    protected void mostrarErrorEliminacion(String tipoRegistro, RuntimeException ex) {
        mostrarErrorComun("No se pudo eliminar el " + tipoRegistro + ": " + ex.getMessage());
    }

    // Muestra la confirmación de una eliminación exitosa.
    protected void mostrarEliminacionExitosa(String tipoRegistro, String id,
            String consecuencia) {
        String mensaje = "Se eliminó el " + tipoRegistro
                + " correctamente: " + id + ".";

        if (consecuencia != null && !consecuencia.trim().isEmpty()) {
            mensaje = mensaje + "\n" + consecuencia;
        }

        JOptionPane.showMessageDialog(this, mensaje,
                "Eliminación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    // Panel con cuatro botones en columna, usado por los menús.
    protected JPanel crearPanelMenu() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBackground(Estilo.FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(55, 230, 55, 230));
        return panel;
    }

    // Panel de búsqueda por ID. Presionar Enter en el campo equivale a pulsar Buscar.
    protected JPanel crearPanelBusqueda(JTextField campoId, JButton btnBuscar, JButton btnMostrarTodos, JLabel lblResultados, String ejemploId) {
        campoId.setToolTipText("Escribe el ID completo, por ejemplo " + ejemploId); //Al dejar el mouse casi 1 segundo en el cuadro de búsqueda aparece tal mensaje
        enterPresionaBoton(campoId, btnBuscar); 

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        panel.setBackground(Estilo.FONDO);
        panel.add(crearEtiqueta("Buscar por ID:"));
        panel.add(campoId);
        panel.add(btnBuscar);
        panel.add(btnMostrarTodos);
        panel.add(lblResultados);
        return panel;
    }

    // Al presionar Enter dentro del campo se pulsa el botón indicado.
    protected void enterPresionaBoton(JTextField campo, JButton boton) {
        campo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boton.doClick();
            }
        });
    }

    // El botón solo está habilitado mientras hay una fila seleccionada en la tabla.
    protected void habilitarBotonConSeleccion(JTable tabla, JButton boton) {
        boton.setEnabled(false);
        tabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                boton.setEnabled(tabla.getSelectedRow() != -1);
            }
        });
    }

    // Indica cuántas filas se muestran o avisa que la tabla está vacía.
    protected void mostrarCantidad(JLabel etiqueta, DefaultTableModel modelo, String plural) {
        int cantidad = modelo.getRowCount();
        if (cantidad == 0) {
            etiqueta.setText("No hay " + plural + " para mostrar.");
        } else {
            etiqueta.setText("Total mostrado: " + cantidad);
        }
    }

    // Agrupa los botones de género (solo uno puede estar marcado) y deja M seleccionado.
    protected JPanel crearPanelGenero(JRadioButton rbM, JRadioButton rbF, JRadioButton rbO) {
        rbM.setToolTipText("Masculino"); //Al pasar el mouse por encima de su botón casi 1 segundo se presenta el texto
        rbF.setToolTipText("Femenino");//Al pasar el mouse por encima de su botón casi 1 segundo se presenta el texto
        rbO.setToolTipText("Otro"); //Al pasar el mouse por encima de su botón casi 1 segundo se presenta el texto
        rbM.setSelected(true);

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbM);
        grupo.add(rbF);
        grupo.add(rbO);

        JPanel panel = new JPanel(new GridLayout(1, 3, 2, 2));
        panel.setBackground(Estilo.FONDO);
        panel.add(rbM);
        panel.add(rbF);
        panel.add(rbO);
        return panel;
    }

    //Obtiene el género seleccionado por el usuario
    protected String obtenerGenero(JRadioButton rbF, JRadioButton rbO) {
        if (rbF.isSelected()) {
            return "F";
        }
        if (rbO.isSelected()) {
            return "O";
        }
        return "M";
    }

    protected JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setFont(Estilo.FUENTE_TEXTO);
        tabla.setForeground(Estilo.TEXTO);
        tabla.setBackground(Color.WHITE);
        tabla.setSelectionBackground(Estilo.SELECCION);
        tabla.setSelectionForeground(Estilo.TITULO);
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setFont(Estilo.FUENTE_TEXTO);
        tabla.getTableHeader().setBackground(Estilo.PRIMARIO);
        tabla.getTableHeader().setForeground(Color.WHITE);
        return tabla;
    }

    protected JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        panel.setBackground(Estilo.FONDO);
        return panel;
    }
}
