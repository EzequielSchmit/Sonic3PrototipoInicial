package logica.colisiones;

import logica.Piso;
import logica.Sonic;

public interface VisitorDeColisiones {

    /**
     * Devuelve true si es posible que se atraviesen y false si no.
     * */
    boolean chocarCon(Sonic s);

    boolean chocarCon(Piso p);

}
