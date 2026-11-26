package colegio.frame;

import static colegio.frame.Estilo.*;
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
        super("Menu principal", colegio);
        setResizable(false);
    }
    

   
    
    @Override
    public void mostrar() {
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(13, 1));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        
        panelPrincipal.setBackground(FONDO); //Se cambia el color de fondo
        
        JLabel lblTitulo = new JLabel("Menu del Colegio", SwingConstants.CENTER);
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.BLACK); // Texto negro
        
        
        JButton btnSalir = new JButton("Salir");
        btnSalir.setOpaque(false);
        btnSalir.setForeground(Color.BLACK);
        btnSalir.setFont(FUENTE_TEXTO);
        
        // Crear los botones individuales
        JButton btnCrearCurso = new JButton("Crear Nuevo Curso");
        JButton btnIngresarAlumno = new JButton("Ingresar Nuevo Alumno");
        JButton btnIngresarProfesor = new JButton("Ingresar Nuevo Profesor");
        JButton btnMostrarCursos = new JButton("Mostrar Lista de Cursos");
        JButton btnMostrarAlumnos = new JButton("Mostrar Lista de Alumnos");
        JButton btnMostrarProfesores = new JButton("Mostrar Lista de Profesores");
        JButton btnGestionarCursos = new JButton("Gestionar Cursos Creados");
        JButton btnBusquedaCurso = new JButton("Buscar Curso por ID");
        JButton btnBusquedaAlumno = new JButton("Buscar Alumno por ID");
        JButton btnBusquedaProfesor = new JButton("Buscar Profesor por ID");
        JButton btnMostrarRanking = new JButton("Mostrar Ranking de Alumnos");
        JButton btnMostrarHistorial = new JButton("Mostrar Historial de operaciones");
        
        
        
        
        
        btnIngresarAlumno.setOpaque(false);
        btnIngresarAlumno.setForeground(Color.BLACK);
        
        btnIngresarProfesor.setOpaque(false);
        btnIngresarProfesor.setForeground(Color.BLACK);
        
        btnCrearCurso.setOpaque(false);
        btnCrearCurso.setForeground(Color.BLACK);
       
        btnMostrarCursos.setOpaque(false);
        btnMostrarCursos.setForeground(Color.BLACK);
        
        btnMostrarAlumnos.setOpaque(false);
        btnMostrarAlumnos.setForeground(Color.BLACK);
        
        btnMostrarProfesores.setOpaque(false);
        btnMostrarProfesores.setForeground(Color.BLACK);
        
        btnGestionarCursos.setOpaque(false);
        btnGestionarCursos .setForeground(Color.BLACK);
        
        btnBusquedaCurso.setOpaque(false);
        btnBusquedaCurso.setForeground(Color.BLACK);
        
        btnBusquedaAlumno.setOpaque(false);
        btnBusquedaAlumno.setForeground(Color.BLACK);
        
        btnBusquedaProfesor.setOpaque(false);
        btnBusquedaProfesor.setForeground(Color.BLACK);
        
        btnMostrarRanking.setOpaque(false);
        btnMostrarRanking.setForeground(Color.BLACK);
        
        btnMostrarHistorial.setOpaque(false);
        btnMostrarHistorial.setForeground(Color.BLACK);
        

        // Incorporación al panel visual de la ventana
        panelPrincipal.add(lblTitulo);
        panelPrincipal.add(btnCrearCurso);
        panelPrincipal.add(btnIngresarAlumno);
        panelPrincipal.add(btnIngresarProfesor);
        panelPrincipal.add(btnMostrarCursos);
        panelPrincipal.add(btnMostrarProfesores);
        panelPrincipal.add(btnGestionarCursos);
        panelPrincipal.add(btnBusquedaCurso);
        panelPrincipal.add(btnBusquedaAlumno);
        panelPrincipal.add(btnBusquedaProfesor);
        panelPrincipal.add(btnMostrarRanking);
        panelPrincipal.add(btnMostrarHistorial);
        panelPrincipal.add(btnSalir);
        
        
        
        btnSalir.addActionListener(e -> {
         
            int respuesta = JOptionPane.showConfirmDialog(
                this, "¿Quieres cerrar el programa?",
                "Salir", JOptionPane.YES_NO_OPTION
            );
            if (respuesta == JOptionPane.YES_OPTION) {
                this.dispose();
                }
        });
        
        
        btnCrearCurso.addActionListener((ActionEvent e) -> {
            this.dispose();
            new CursoVista(this.colegio).mostrar(); 
        });
        
        btnIngresarAlumno.addActionListener((ActionEvent e) -> {
            this.dispose();
            new AlumnoVista(this.colegio).mostrar(); 
        });
        
        // Fin de la construcción: agregar el panel y hacer visible el frame
        this.add(panelPrincipal);
        this.setVisible(true);
    }
}

