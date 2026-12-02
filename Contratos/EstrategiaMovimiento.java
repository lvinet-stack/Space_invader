
package Contratos;

import Modelo.Enemigos.Enemigo;
//Patron que da la forma de moverse y se separa del enemigo, este puede cambiarse.
@FunctionalInterface
public interface EstrategiaMovimiento {
    void mover(Enemigo enemigo);
}
