
package Contratos;

import Modelo.Jugador;
//Interfaz funcional que permite escribir cada efecto como un lambda.
@FunctionalInterface
public interface EfectoPowerUp {
    void aplicar(Jugador jugador);
}
