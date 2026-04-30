package logica;

import logica.colisiones.ColisionadorDePiso;
import logica.colisiones.VisitorDeColisiones;

import java.awt.*;

public class Piso extends Estructura {
    protected Piso(Point position){
        super(position, new Dimension(80, 40));
    }

    @Override
    public String getNombreIcono() {
        return "grass.png";
    }

    @Override
    public void actualizarX() {

    }

    @Override
    public void actualizarY() {

    }

    @Override
    public boolean aceptar(VisitorDeColisiones visitor) {
        return visitor.chocarCon(this);
    }

    @Override
    public VisitorDeColisiones getVisitorDeColisiones() {
        return new ColisionadorDePiso(this);
    }
}
