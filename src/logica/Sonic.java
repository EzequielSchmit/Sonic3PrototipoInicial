package logica;

import logica.colisiones.ColisionadorDeSonic;
import logica.colisiones.VisitorDeColisiones;

import java.awt.*;

public class Sonic extends EntidadViva {

    public Sonic(Point position, Dimension dimension){
        super(position, dimension);
    }

    public String getNombreIcono(){
        return "sonic.jpg";
    }

    @Override
    public boolean aceptar(VisitorDeColisiones visitor) {
        return visitor.chocarCon(this);
    }

    @Override
    public VisitorDeColisiones getVisitorDeColisiones() {
        return new ColisionadorDeSonic(this);
    }
}
