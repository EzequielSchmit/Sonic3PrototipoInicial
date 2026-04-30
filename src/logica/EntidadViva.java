package logica;

import java.awt.*;

/**
 * Esta clase representa a las entidades que están vivas, es decir que son personajes,
 * enemigos, etc., que tienen la capacidad de moverse, y les afecta la gravedad.
 */

public abstract class EntidadViva extends Entidad {


    final int GRAVITY_ACEL = 1,
              RUN_ACEL = 3,
              JUMP_VEL = 12,
              MAX_VEL_X = 10;

    protected AccionDeMovimiento accionX = AccionDeMovimiento.ESTATICO,
                                 accionY = AccionDeMovimiento.ESTATICO;

    protected int acelX = 0, acelY = 0;
    protected int velX = 0, velY = 0;

    protected EntidadViva(Point position, Dimension dimension){
        super(position, dimension, true);
    }

    public Point getVelocity(){
        return new Point(velX, velY);
    }

    public void setVelocity(int velX, int velY){
        this.velX = velX;
        this.velY = velY;
    }

    public Point getAcceleration(){
        return new Point(acelX, acelY);
    }

    public void setAcceleration(int acelX, int acelY){
        this.acelX = acelX;
        this.acelY = acelY;
    }

    public void setAccionDeMovimientoEnX(AccionDeMovimiento accion) {
        if (accion == AccionDeMovimiento.ESTATICO && accionY == AccionDeMovimiento.CAIDA)
            return;
        accionX = accion;
    }

    public void setAccionDeMovimientoEnY(AccionDeMovimiento accion) {
        //Si intenta saltar pero esta cayendo retorna sin saltar
        if (accion == AccionDeMovimiento.SALTO && accionY == AccionDeMovimiento.CAIDA)
            return;
        accionY = accion;
    }

    public void actualizarX(){
        switch (accionX){
            case IZQUIERDA -> acelX = -RUN_ACEL;
            case DERECHA -> acelX = RUN_ACEL;
            default -> {
                acelX = 0;
                velX = 0;
            }
        }

        velX = acelX > 0 ? Math.min(velX + acelX, MAX_VEL_X) : Math.max(velX + acelX, -MAX_VEL_X);
        translate(velX, 0);
    }

    @Override
    public void actualizarY() {

        switch (accionY){
            case SALTO -> {
                velY = -JUMP_VEL;
                acelY = GRAVITY_ACEL;
                accionY = AccionDeMovimiento.CAIDA;
            }
            case CAIDA -> {
                //Habria que chequear si hay piso abajo.
            }
            default -> {
                acelY = 0;
//                accionX = AccionDeMovimiento.ESTATICO;
            }
        }

        velY += acelY;
        translate(0, velY);
    }
}
