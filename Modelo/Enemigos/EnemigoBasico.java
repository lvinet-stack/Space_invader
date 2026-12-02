package Modelo.Enemigos;

import Modelo.Proyectil;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

//el enemigo base, no dispara y vale 10 puntos, muere con un golpe
public class EnemigoBasico extends Enemigo {

    public EnemigoBasico(double x, double y) {
        super(x, y, 30, 30, 10, 1); 
    }

    //no dispara y devulve una lista vacia
    @Override
    public List<Proyectil> disparar() {
        return new ArrayList<>();
    }

    @Override
    public void dibujar(Graphics2D g) {
        String[] enemigo = {
            "  ##  ",
            " #### ",
            "######",
            "##  ##",
            "######",
            "# ## #"
        };

        dibujarSprite(g, enemigo, (int) getX(), (int) getY(), 5, Color.GREEN);
    }
}
