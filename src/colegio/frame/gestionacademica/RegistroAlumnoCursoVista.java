package colegio.frame.gestionacademica;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class RegistroAlumnoCursoVista extends BaseFrame {

    public RegistroAlumnoCursoVista(Colegio colegio) {
        this(colegio, new InicioVista(colegio));
    }

    public RegistroAlumnoCursoVista(Colegio colegio, BaseFrame vistaAnterior) {
        super("Gestión escolar - Inscripciones", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
            setLayout(new BorderLayout(10, 10));
     
        add(crearTitulo("Registrar alumno en Curso"), BorderLayout.NORTH);
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);

        JButton btnAlumnoCurso = crearBoton(
                "Alumno-Curso (sin implementar)", Estilo.NEUTRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnAlumnoCurso);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);
        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));
}}
