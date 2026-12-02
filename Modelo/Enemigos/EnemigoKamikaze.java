package Modelo.Enemigos;

import Modelo.Proyectil;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

//enemigo que no dispara, se lanza contra el jugador y vale 30 puntos
public class EnemigoKamikaze extends Enemigo {

    public EnemigoKamikaze(double x, double y) {
        super(x, y, 25, 25, 30, 1);
        //movimeinto por defecto, en GestorNiveles se cambia segun el nivel
        setEstrategiaMovimiento(DESCENSO);
    }

    @Override
    public List<Proyectil> disparar() { return new ArrayList<>(); }

    @Override
    public void dibujar(Graphics2D g) {
        String[] enemigo = {
            "#######",
            " ## ## ",
            " ## ##",
            " ## ## ",
            " ##### ",
            "  ###   "
        };

        dibujarSprite(g, enemigo, (int) getX(), (int) getY(), 5, Color.RED);
    }
}
