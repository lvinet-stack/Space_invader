package Modelo;

import Contratos.Colisionable;
import java.awt.Color;
import java.awt.Graphics2D;

//la bala del jugador sube (su direccion es -1)
public class ProyectilJugador extends Proyectil {
    private Color color;

    // constructor por defecto, es amarilla y su velocidad es de 8
    public ProyectilJugador(double x, double y) {
        super(x, y, 6, 15, 8, 1, -1);
        this.color = Color.YELLOW;
    }
    
    //sobrecarga el constructor para cambiar la velocidad y el color.
    public ProyectilJugador(double x, double y, int velocidad, Color color) {
        super(x, y, 6, 15, velocidad, 1, -1);
        this.color = color;
    }

    //al chocar con algo la bala desaparece.
    @Override
    public void alColisionar(Colisionable otro) { destruir(); }

    @Override
    public void dibujar(Graphics2D g) {
        g.setColor(color);
        g.fillRect((int) getX(), (int) getY(), getAncho(), getAlto());
    }
}
