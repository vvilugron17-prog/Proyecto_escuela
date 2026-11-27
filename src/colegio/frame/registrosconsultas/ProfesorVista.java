package colegio.frame.registrosconsultas;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

// Ventana para registrar profesores y consultar los que ya existen.
public class ProfesorVista extends BaseFrame {

    public ProfesorVista(Colegio colegio) {
        super("Gestion escolar - Profesores", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
            setLayout(new BorderLayout(10, 10));
     
        add(crearTitulo("Profesor"), BorderLayout.NORTH);
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);

        JButton btnRanking = crearBoton(
                "Profesor (sin implementar)", Estilo.NEUTRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnRanking);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);
        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));

}}