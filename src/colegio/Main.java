package colegio;

// [REQUISITO: Package] [REQUISITO: Menu-Scanner]

import colegio.frame.InicioVista;
import colegio.gestion.*;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        Colegio colegio = new Colegio();

        SwingUtilities.invokeLater(() -> {
        new InicioVista(colegio).mostrar();
    });  
}
}
