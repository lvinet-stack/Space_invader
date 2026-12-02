
package Contratos;

import java.awt.Rectangle;
// Todo lo que pueda chocar tiene una hitbox y decir que este choca
public interface Colisionable {
    // rectangulo de la hitbox para determinar el choque
    Rectangle getLimites();
    // Clase que decide que hay que hacer cuando choca con otro objetivo
    void alColisionar(Colisionable otro);
}
