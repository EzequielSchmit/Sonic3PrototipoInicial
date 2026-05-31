package logica.colisiones;

import logica.AccionDeMovimiento;
import logica.Piso;
import logica.Sonic;

import java.awt.*;

public class ColisionadorDeSonic implements VisitorDeColisiones {

    private Sonic sonic;

    public ColisionadorDeSonic(Sonic sonic){
        this.sonic = sonic;
    }

    @Override
    public boolean chocarCon(Sonic s) { return false; }

    @Override
    public boolean chocarCon(Piso p) {
//        Point vel = sonic.getVelocity();
//        sonic.setVelocity(vel.x, 0);
//        sonic.setAccionDeMovimientoEnY(AccionDeMovimiento.ESTATICO);
        sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.ESTATICO);

        return false;
    }

    /*
    chocarCon(PowerUp p){
        sonic.aplicar(p);
    }
    * */

}
