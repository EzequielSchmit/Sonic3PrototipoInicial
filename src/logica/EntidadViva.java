package logica;

import java.awt.*;

/**
 * Esta clase representa a las entidades que están vivas, es decir que son personajes,
 * enemigos, etc., que tienen la capacidad de moverse, y les afecta la gravedad.
 */

public abstract class EntidadViva extends Entidad {


    final int GRAVITY_ACEL = 2,
              RUN_ACEL = 4,
              JUMP_VEL = 19,
              MAX_VEL_X = 10;

    protected AccionDeMovimiento accionX = AccionDeMovimiento.ESTATICO,
                                 accionY = AccionDeMovimiento.ESTATICO;

    protected int acelX = 0, acelY = 0;
    protected int velX = 0, velY = 0;
    protected double friccionPorc = 0.15;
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

    public AccionDeMovimiento getAccionX(){
        return accionX;
    }

    public void setAccionDeMovimientoEnX(AccionDeMovimiento accion) {

        if (accion == AccionDeMovimiento.ESTATICO && accionY == AccionDeMovimiento.CAIDA)
            return;
        accionX = accion;
    }

    public AccionDeMovimiento getAccionY(){
        return accionY;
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
            case ESTATICO -> {
                acelX = 0;
//                velX = 0;
            }
            default -> {}
        }
        if (acelX != 0){
//            velX = acelX > 0 ? Math.min(velX + acelX, MAX_VEL_X) : Math.max(velX + acelX, -MAX_VEL_X);
            velX += acelX;
            if (Math.abs(velX) > MAX_VEL_X){
                velX = acelX < 0 ? -MAX_VEL_X : MAX_VEL_X;
            }
        } else {
            velX = (int)(velX*(1-friccionPorc));
            velX = Math.abs(velX) < 2 ? 0 : velX;
        }
        translate(velX, 0);
    }

    @Override
    public void actualizarY() {

        if (accionY == AccionDeMovimiento.SALTO) {
            velY = -JUMP_VEL;
            accionY = AccionDeMovimiento.CAIDA;
        }

        acelY = GRAVITY_ACEL;

        velY += acelY;
        velY = Math.min(velY, 15);
        translate(0, velY);
    }
}
