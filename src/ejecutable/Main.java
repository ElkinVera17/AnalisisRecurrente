package ejecutable;

import controlador.MenuControlador;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MenuControlador controlador = new MenuControlador();
                controlador.iniciar();
            }
        });
    }
}