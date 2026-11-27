package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

// Ventana para registrar cursos y consultar los cursos existentes.
public class CursoVista extends BaseFrame {


    public CursoVista(Colegio colegio) {
        super("Gestion escolar - Cursos", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
            setLayout(new BorderLayout(10, 10));
     
        add(crearTitulo("Curso"), BorderLayout.NORTH);
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);

        JButton btnCurso = crearBoton(
                "Curso (sin implementar)", Estilo.NEUTRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnCurso);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);
        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));

}}