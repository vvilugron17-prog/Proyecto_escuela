package colegio.frame;

import colegio.gestion.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.*;

public class CursoVista extends BaseFrame {
    
    public CursoVista(Colegio colegio) {
        super("Crear nuevo curso", colegio);
        setSize(350, 200);
    }
    @Override
        public void mostrar() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.setBackground(new Color(27, 40, 56));
 
        JLabel lblNombre = new JLabel("Ingrese el nombre del curso: ");
        JLabel lblApellido = new JLabel("Ingrese las horas semanales: ");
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
        this.setVisible(true); 
    }
}
    

