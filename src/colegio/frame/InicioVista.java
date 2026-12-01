package colegio.frame;

import colegio.gestion.Colegio;
import colegio.frame.gestionacademica.GestionAcademicaVista;
import colegio.frame.registrosconsultas.RegistrosConsultasVista;
import colegio.frame.reportes.ReportesVista;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

// Ventana principal del programa.
public class InicioVista extends BaseFrame {

    public InicioVista(Colegio colegio) {
        super("Gestión escolar - Inicio", colegio);
        construirVista();
    }

    @Override
    public void mostrar() {
        setVisible(true);
    }

    @Override
    public void construirVista() {
        setLayout(new BorderLayout(10, 10));
        add(crearTitulo(colegio.getNombreColegio()), BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 10, 10));
        panelBotones.setBackground(Estilo.FONDO);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(55, 230, 55, 230));

        JButton btnRegistros = crearBoton("1. REGISTROS Y CONSULTAS", Estilo.PRIMARIO);
        JButton btnGestion = crearBoton("2. GESTIÓN ACADÉMICA", Estilo.PRIMARIO);
        JButton btnReportes = crearBoton("3. REPORTES", Estilo.PRIMARIO);
        JButton btnSalir = crearBoton("SALIR", Estilo.NEUTRO);

        panelBotones.add(btnRegistros);
        panelBotones.add(btnGestion);
        panelBotones.add(btnReportes);
        panelBotones.add(btnSalir);
        add(panelBotones, BorderLayout.CENTER);

        btnRegistros.addActionListener(e -> cambiarVentana(new RegistrosConsultasVista(colegio)));
        btnGestion.addActionListener(e -> cambiarVentana(new GestionAcademicaVista(colegio)));
        btnReportes.addActionListener(e -> cambiarVentana(new ReportesVista(colegio)));
        btnSalir.addActionListener(e -> salirDelSistema());
    }
}
