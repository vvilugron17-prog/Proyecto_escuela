package colegio;

// [REQUISITO: Package]

import colegio.frame.InicioVista;
import colegio.gestion.Colegio;
import colegio.gestion.DatosPrecargados;
import java.io.File;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
            // Se intenta recuperar el Colegio guardado. Solo se precarga cuando
            // el archivo todavía no existe 
            File archivoDatos = new File("colegio_datos.dat");
            Colegio colegio;

            if (archivoDatos.exists()) {
                colegio = Colegio.cargar();
                if (colegio == null) {
                    String mensaje = "No se pudieron recuperar los datos guardados.\n"
                            + "El archivo se conservará y no se crearán datos encima.";
                    JOptionPane.showMessageDialog(null, mensaje,
                            "Error al cargar", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                colegio = new Colegio();
                DatosPrecargados.cargar(colegio);
            }

            new InicioVista(colegio).mostrar();
            }
        });
    }
}
