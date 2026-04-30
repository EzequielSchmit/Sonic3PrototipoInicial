package logica.colisiones;

public interface Colisionable {

    /**
     * Devuelve true si es posible que se atraviesen y false si no.
     * */
    boolean aceptar(VisitorDeColisiones visitor);

    VisitorDeColisiones getVisitorDeColisiones();

}
