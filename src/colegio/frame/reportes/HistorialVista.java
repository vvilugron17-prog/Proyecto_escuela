package colegio.frame.reportes;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

// Ventana que muestra las operaciones registradas por el sistema.
public class HistorialVista extends BaseFrame {

    public HistorialVista(Colegio colegio) {
        super("Gestion escolar - Historial", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
     
        add(crearTitulo("Historial"), BorderLayout.NORTH);
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);

        JButton btnHistorial = crearBoton(
                "Historial (sin implementar)", Estilo.NEUTRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnHistorial);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);

        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));
}}
