package logica;

import grafica.Sprite;
import logica.colisiones.Colisionable;

import java.awt.*;

public abstract class Entidad implements Colisionable {


    protected Rectangle hitBox;
    protected boolean entidadAtravesable = false;

    protected Entidad(Point position, Dimension dimension, boolean entidadAtravesable) {
        this.hitBox = new Rectangle(position, dimension);
        this.entidadAtravesable = entidadAtravesable;
    }

    protected Entidad() {
        this(new Point(0, 0), new Dimension(0, 0), false);
    }

    public Dimension getDimension() {
        return hitBox.getSize();
    }

    public Point getPosition() {
        return hitBox.getLocation();
    }

    public void setPosition(int x, int y) {
        hitBox = new Rectangle(new Point(x,y), hitBox.getSize());
    }

    public Rectangle getHitBox() {
        return hitBox;
    }

    public void translate(int dx, int dy) {
        hitBox.translate(dx, dy);
    }

    public String toString() {
        return "@Entidad:{ position:" + getPosition().toString() + ", dimension:" + getDimension().toString() + ", nombreIcono:" + getNombreIcono() + " }";
    }

    public boolean isEntidadAtravesable() {
        return entidadAtravesable;
    }

    public abstract void actualizarX();

    public abstract void actualizarY();

    public abstract String getNombreIcono();

}

