package colegio.frame.gestionacademica;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

// Sección reservada para las operaciones académicas de los cursos.
public class GestionAcademicaVista extends BaseFrame {

    public GestionAcademicaVista(Colegio colegio) {
        super("Gestión escolar - Gestión académica", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Gestión académica"), BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);

        JButton btnGestionarCursos = crearBoton(
                "Gestionar cursos (sin implementar)", Estilo.NEUTRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnGestionarCursos);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);

        btnGestionarCursos.addActionListener(e ->
                cambiarVentana(new RegistroAlumnoCursoVista(colegio, new GestionAcademicaVista(colegio))));
        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));
    }
}
