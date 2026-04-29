package logica;

import grafica.Sprite;

import java.awt.*;

public abstract class Entidad {

    protected Point position;
    protected Dimension dimension;

    protected Entidad(Point position, Dimension dimension){
        this.dimension = new Dimension(dimension);
        this.position = new Point(position);
    }

    protected Entidad(){
        this(new Point(0,0), new Dimension(0,0));
    }

    public Dimension getDimension() {
        return new Dimension(dimension);
    }

    public Point getPosition() {
        return new Point(position);
    }

    public void translate(int dx, int dy) {
        position.translate(dx, dy);
    }

    public void setPosition(int x, int y) {
        position.setLocation(x, y);
    }

    public abstract String getNombreIcono();

    public String toString(){
        return "@Entidad:{ position:"+position.toString()+", dimension:" + dimension.toString() + ", nombreIcono:" + getNombreIcono() + " }";
    }

    public abstract void actualizar();
}

