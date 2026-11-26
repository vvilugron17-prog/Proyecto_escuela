package colegio.frame;

import colegio.gestion.*;
import javax.swing.*;

public abstract class BaseFrame extends JFrame {
 protected Colegio colegio;
 public BaseFrame(String titulo, Colegio colegio) {
    super(titulo);
    this.colegio = colegio;
    setSize(450, 480);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 }
 
 public abstract void mostrar();
}


