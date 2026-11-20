package colegio.frame;

import colegio.gestion.*;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class InicioVista extends BaseFrame {
    
    private JPanel panelPrincipal;
    
    public InicioVista(Colegio colegio) {
        // Pasamos el título y el backend único al constructor padre
        super("Menu principal", colegio);
        setSize(450, 480);
        setResizable(false);
    }
    
    private JPanel agregarComponenteCentrado(Component comp){
        JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER));
        fila.add(comp);
        fila.setOpaque(false);
        return fila;
    }

    @Override
    public void mostrar() {
        // Layout para formulario (de arriba hacia abajo)
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(10, 1));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        
        // --- Cambios Estéticos (Colores y Fuentes) ---
        // Color RGB oscuro similar al fondo de Steam
        panelPrincipal.setBackground(new Color(27, 40, 56));
        Font fuenteTitulo = new Font("Arial", Font.BOLD, 16);
        Font fuenteEtiquetas = new Font("Arial", Font.PLAIN, 12);
        
        JLabel lblTitulo = new JLabel("Menu");
        lblTitulo.setFont(fuenteTitulo);
        lblTitulo.setForeground(Color.WHITE); // Texto blanco
        panelPrincipal.add(agregarComponenteCentrado(lblTitulo));
        
        JLabel lblMenu = new JLabel("Menu principal");
        lblMenu.setForeground(Color.WHITE);
        panelPrincipal.add(lblMenu);
        
      
        
        JLabel lblCrearAlumno = new JLabel("Crear alumno");
        lblCrearAlumno.setForeground(Color.WHITE);
        panelPrincipal.add(lblCrearAlumno);
 
        JLabel lblCrearCurso = new JLabel("Crear curso");
        lblCrearAlumno.setForeground(Color.WHITE);
        panelPrincipal.add(lblCrearCurso);
        
        // Crear los botones individuales
        JButton btnCrearAlumno = new JButton("Crear nuevo alumno");
        JButton btnCrearCurso = new JButton("Crear nuevo curso");
        
        // Quitar fondos grises nativos para que combine con el panel oscuro
        btnCrearAlumno.setOpaque(false);
        btnCrearAlumno.setForeground(Color.WHITE);
        btnCrearCurso.setOpaque(false);
        btnCrearCurso.setForeground(Color.WHITE);
       
        
       JButton btnSalir = new JButton("Salir");
        btnSalir.setBackground(new Color(102, 192, 244)); 
        btnSalir.setForeground(Color.BLACK);
        btnSalir.setFont(new Font("Arial", Font.BOLD, 14));
        panelPrincipal.add(btnSalir);

        
        // Incorporación al panel visual de la ventana
        panelPrincipal.add(btnCrearAlumno);
        panelPrincipal.add(btnCrearCurso);
        panelPrincipal.add(btnSalir);
        
        
        
        btnSalir.addActionListener(e -> {
         
            int respuesta = JOptionPane.showConfirmDialog(
                this, "¿Quieres cerrar el programa?",
                "Salir", JOptionPane.YES_NO_OPTION
            );
            if (respuesta == JOptionPane.YES_OPTION) {
                this.dispose(); // Destruimos la ventana actual de compra
                }
        });
        
        
        btnCrearCurso.addActionListener((ActionEvent e) -> {
            this.dispose();
            new CursoVista(this.colegio).mostrar(); 
        });
        
        btnCrearAlumno.addActionListener((ActionEvent e) -> {
            this.dispose();
            new AlumnoVista(this.colegio).mostrar(); 
        });
        
        // Fin de la construcción: agregar el panel y hacer visible el frame
        this.add(panelPrincipal);
        this.setVisible(true);
    }
}

