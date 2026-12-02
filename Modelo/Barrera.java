package Modelo;

import Contratos.Colisionable;
import java.awt.Color;
import java.awt.Graphics2D;

//barreras que protegen al jugador de los poryectiles, se rompen por cada disparo y cambian de color segun la duracion que le queda
public class Barrera extends EntidadJuego {
    private int resistencia;
    private final int resistenciaMaxima = 10;

    public Barrera(double x, double y) {
        super(x, y, 60, 30);
        this.resistencia = resistenciaMaxima;
    }

    //cuando la resistencia llega a 0 se rompe
    public void recibirDanio(int danio) {
        resistencia -= danio;
        if (resistencia <= 0) destruir();
    }

    // no se mueve y por eso queda vacio
    @Override
    public void actualizar() { }

    //Cambia el color segun la resitencia que le queda
    @Override
    public void dibujar(Graphics2D g) {
        if (resistencia > resistenciaMaxima * 0.6) g.setColor(Color.GREEN);
        else if (resistencia > resistenciaMaxima * 0.3) g.setColor(Color.YELLOW);
        else g.setColor(Color.RED);
        g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
    }

    @Override
    public void alColisionar(Colisionable otro) { }
}
