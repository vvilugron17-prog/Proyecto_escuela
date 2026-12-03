package colegio.frame.reportes;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;
import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JPanel;

// Menú para elegir el reporte que se desea consultar.
public class ReportesVista extends BaseFrame {

    public ReportesVista(Colegio colegio) {
        super("Gestión escolar - Reportes", colegio);
        construirVista();
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo("Reportes"), BorderLayout.NORTH);

        JPanel panelBotones = crearPanelMenu();

        JButton btnRanking = crearBoton("Ranking", Estilo.PRIMARIO);
        JButton btnPromedios = crearBoton("Promedios", Estilo.PRIMARIO);
        JButton btnHistorial = crearBoton("Historial", Estilo.PRIMARIO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnRanking);
        panelBotones.add(btnPromedios);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);

        btnRanking.addActionListener((ActionEvent e) -> {
            cambiarVentana(new RankingVista(colegio));
        });
        btnPromedios.addActionListener((ActionEvent e) -> {
            cambiarVentana(new PromediosVista(colegio));
        });
        btnHistorial.addActionListener((ActionEvent e) -> {
            cambiarVentana(new HistorialVista(colegio));
        });
        btnVolver.addActionListener((ActionEvent e) -> {
            cambiarVentana(new InicioVista(colegio));
        });
    }
}
