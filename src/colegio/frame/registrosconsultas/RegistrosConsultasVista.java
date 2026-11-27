package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

// Menu para elegir que tipo de registro se desea consultar o realizar.
public class RegistrosConsultasVista extends BaseFrame {

    public RegistrosConsultasVista(Colegio colegio) {
        super("Gestion escolar - Registros y consultas", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Registros y consultas"), BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(55, 230, 55, 230));

        JButton btnAlumnos = crearBoton("Alumnos", Estilo.PRIMARIO);
        JButton btnCursos = crearBoton("Cursos", Estilo.PRIMARIO);
        JButton btnProfesores = crearBoton("Profesores", Estilo.PRIMARIO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnAlumnos);
        panelBotones.add(btnCursos);
        panelBotones.add(btnProfesores);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);

        
        //TAREA 1. cargar tabla
        btnAlumnos.addActionListener(e -> cargarTabla(new AlumnoVista(colegio)));
        btnCursos.addActionListener(e -> cambiarVentana(new CursoVista(colegio)));
        btnProfesores.addActionListener(e -> cambiarVentana(new ProfesorVista(colegio)));
        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));
    }
    
    private void cargarTabla(BaseFrame siguiente) {
        cambiarVentana(siguiente);
    }
}
