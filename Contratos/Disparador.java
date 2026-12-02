
package Contratos;

import java.util.List;
import Modelo.Proyectil;

//interfaz para los que disparan (osea el jugador y enemigos).
public interface Disparador {
    //Devuelve una lista ya que a veces dispara varias balas o ninguna.
    List<Proyectil> disparar();
}
