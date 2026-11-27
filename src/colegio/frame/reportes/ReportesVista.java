package colegio.frame.reportes;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

// Menu para elegir el reporte que se desea consultar.
public class ReportesVista extends BaseFrame {

    public ReportesVista(Colegio colegio) {
        super("Gestion escolar - Reportes", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Reportes"), BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(55, 230, 55, 230));

        JButton btnRanking = crearBoton("Ranking", Estilo.PRIMARIO);
        JButton btnPromedios = crearBoton("Promedios", Estilo.PRIMARIO);
        JButton btnHistorial = crearBoton("Historial", Estilo.PRIMARIO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnRanking);
        panelBotones.add(btnPromedios);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);

        btnRanking.addActionListener(e -> cambiarVentana(new RankingVista(colegio)));
        btnPromedios.addActionListener(e -> cambiarVentana(new PromediosVista(colegio)));
        btnHistorial.addActionListener(e -> cambiarVentana(new HistorialVista(colegio)));
        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));
    }
}
