package logica;

import logica.colisiones.VisitorDeColisiones;

import java.awt.*;

public abstract class Estructura extends Entidad {

    protected Estructura(Point position, Dimension dimension){
        super(position, dimension, false);
    }

}
