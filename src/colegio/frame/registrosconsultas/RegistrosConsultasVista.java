package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;
import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JPanel;

// Menú para elegir qué tipo de registro se desea consultar o realizar.
public class RegistrosConsultasVista extends BaseFrame {

    public RegistrosConsultasVista(Colegio colegio) {
        super("Gestión escolar - Registros y consultas", colegio);
        construirVista();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Registros y consultas"), BorderLayout.NORTH);

        JPanel panelBotones = crearPanelMenu();

        JButton btnAlumnos = crearBoton("Alumnos", Estilo.PRIMARIO);
        JButton btnCursos = crearBoton("Cursos", Estilo.PRIMARIO);
        JButton btnProfesores = crearBoton("Profesores", Estilo.PRIMARIO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnAlumnos);
        panelBotones.add(btnCursos);
        panelBotones.add(btnProfesores);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);

        btnAlumnos.addActionListener((ActionEvent e) -> {
            cambiarVentana(new AlumnoVista(colegio));
        });

        btnCursos.addActionListener((ActionEvent e) -> {
            cambiarVentana(new CursoVista(colegio));
        });

        btnProfesores.addActionListener((ActionEvent e) -> {
            cambiarVentana(new ProfesorVista(colegio));
        });

        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new InicioVista(colegio));
        });
    }
}
