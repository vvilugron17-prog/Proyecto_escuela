package colegio.frame;

import colegio.gestion.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.*;

public class AlumnoVista extends BaseFrame {
    
    public AlumnoVista(Colegio colegio) {
        super("Ingresar nuevo alumno", colegio);
        setSize(350, 200);
    }
    @Override
        public void mostrar() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.setBackground(new Color(27, 40, 56));
        // Leemos los datos directamente desde el objeto 'sistema' heredado de BaseFrame
        JLabel lblNombre = new JLabel("Ingrese el nombre del alumno: ");
        JLabel lblApellido = new JLabel("Ingrese el apellido del alumno: ");
        lblNombre.setForeground(Color.WHITE);
        lblApellido.setForeground(Color.WHITE);
        panel.add(lblNombre);
        panel.add(lblApellido);
        
        JButton btnAtras = new JButton("Atrás");
        btnAtras.addActionListener((e) -> {
            this.dispose();
            new InicioVista(this.colegio).mostrar();
        });
        this.add(btnAtras,BorderLayout.SOUTH);
        this.add(panel,BorderLayout.CENTER);
        this.setVisible(true); // Se hace visible después de que la ventana de compra fue destruida
    }
}
    
