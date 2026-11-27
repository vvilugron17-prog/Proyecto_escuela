package colegio.frame.reportes;

import colegio.frame.BaseFrame;
import colegio.frame.Estilo;
import colegio.frame.InicioVista;

import colegio.gestion.Colegio;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

// aqui mostramos el ranking de alumnos segun sus notas
public class RankingVista extends BaseFrame {

    public RankingVista(Colegio colegio) {
        super("Gestion escolar - Ranking", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
            setLayout(new BorderLayout(10, 10));
     
        add(crearTitulo("Ranking"), BorderLayout.NORTH);
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);

        JButton btnRanking = crearBoton(
                "Ranking (sin implementar)", Estilo.NEUTRO);
        JButton btnVolver = crearBoton("Volver", Estilo.NEUTRO);

        panelBotones.add(btnRanking);
        panelBotones.add(btnVolver);
        add(panelBotones, BorderLayout.CENTER);

        btnVolver.addActionListener(e -> cambiarVentana(new InicioVista(colegio)));

}}
