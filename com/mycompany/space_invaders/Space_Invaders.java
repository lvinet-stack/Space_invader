package com.mycompany.space_invaders;

import UI.VentanaPrincipal;
import javax.swing.SwingUtilities;
//Clase principal para poder arrancar el juego
public class Space_Invaders {

    public static void main(String[] args) {
        // el invokeLater crea la ventana en el hilo de Swing y no en el main
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
