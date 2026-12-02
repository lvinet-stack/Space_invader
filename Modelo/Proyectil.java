package Modelo;

import Contratos.Colisionable;

public abstract class Proyectil extends EntidadJuego {
    private int velocidad;
    private int danio;
    private int direccion;
    
    //clase abstracta, es padre de las balas del jugadro y de los enemigos.
    public Proyectil(double x, double y, int ancho, int alto, int velocidad, int danio, int direccion) {
        super(x, y, ancho, alto);
        this.velocidad = velocidad;
        this.danio = danio;
        this.direccion = direccion;
    }
    
    //mueve la bala en vertical y la destruye si es que se sale de la pantalla
    @Override
    public void actualizar() {
        setY(getY() + (velocidad * direccion));
        if (getY() < -50 || getY() > 1000) { 
            destruir();
        }
    }

    // queda abstracta para que cada tipo de bala decida que hace al chocar
    @Override
    public abstract void alColisionar(Colisionable otro);

    public int getDanio() { return danio; }
}
