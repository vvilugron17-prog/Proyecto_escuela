package colegio.frame;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;

// Colores y fuentes compartidos por todas las ventanas y paneles.
public class Estilo {

    // Paleta inspirada en el escudo del Liceo Zapallar.
    public static final Color FONDO = new Color(201, 209, 241); //Color muy cercano al blanco
    public static final Color TITULO = new Color(10, 5, 134); //Azul oscuro
    public static final Color TEXTO = new Color(35, 35, 74); //Tono azul muy cercano al negro
    public static final Color PRIMARIO = new Color(10, 5, 134); //Otro zul oscuro
    public static final Color EXITO = new Color(176, 251, 3); //Verde
    public static final Color PELIGRO = new Color(236, 105, 105); //Rojo
    public static final Color NEUTRO = new Color(255, 242, 66); //Amarillo
    public static final Color SELECCION = new Color(250, 250, 195); //Tono amarillento muy claro
    public static final Font FUENTE_TITULO = new Font("Arial", Font.BOLD, 20);
    public static final Font FUENTE_TEXTO = new Font("Arial", Font.PLAIN, 14);

    // Los paneles de Gestión académica no son BaseFrame, por eso estos
    // dos métodos viven aquí y BaseFrame los reutiliza.
    public static JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(FUENTE_TEXTO);
        boton.setBackground(color);
        if (color.equals(NEUTRO) || color.equals(PELIGRO) || color.equals(EXITO)) {
            boton.setForeground(TITULO);
        } else {
            boton.setForeground(Color.WHITE);
        }
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        return boton;
    }

    public static JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(FUENTE_TEXTO);
        etiqueta.setForeground(TEXTO);
        return etiqueta;
    }
}
