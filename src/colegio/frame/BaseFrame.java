package colegio.frame;

import colegio.gestion.Colegio;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public abstract class BaseFrame extends JFrame {

    protected Colegio colegio;

    public BaseFrame(String titulo, Colegio colegio) {
        super(titulo);
        this.colegio = colegio;
        setSize(900, 600);
        setMinimumSize(new java.awt.Dimension(760, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        getContentPane().setBackground(Estilo.FONDO);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent evento) {
                salirDelSistema();
            }
        });
    }

    public abstract void construirVista();

    public abstract void mostrar();

    // Cierra la ventana actual y abre la siguiente
    protected void cambiarVentana(BaseFrame siguiente) {
        dispose();
        siguiente.mostrar();
    }

    protected void salirDelSistema() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Deseas cerrar el programa? Los datos se guardarán automáticamente.",
                "Salir", JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            colegio.guardar();
            dispose();
        }
    }

    protected JLabel crearTitulo(String texto) {
        JLabel titulo = new JLabel(texto, SwingConstants.CENTER);
        titulo.setFont(Estilo.FUENTE_TITULO);
        titulo.setForeground(Estilo.TITULO);
        return titulo;
    }

    protected JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(Estilo.FUENTE_TEXTO);
        etiqueta.setForeground(Estilo.TEXTO);
        return etiqueta;
    }

    protected JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(Estilo.FUENTE_TEXTO);
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        return boton;
    }

    protected JTextField crearCampoTexto(int columnas) {
        JTextField campo = new JTextField(columnas);
        campo.setFont(Estilo.FUENTE_TEXTO);
        return campo;
    }

    protected DefaultTableModel crearModelo(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
        };
    }

    protected JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setFont(Estilo.FUENTE_TEXTO);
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
