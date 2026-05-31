package logica.colisiones;

import logica.Entidad;
import logica.EntidadViva;

import java.awt.*;
import java.util.List;

public class GestorDeColisiones {
//    private Nivel nivel;

    public GestorDeColisiones(){
//        this.nivel = nivel;
    }

//    private List<Entidad> getEntidadesConLasQueChocar(){
//        //Idealmente aca devolverias solo las entidades visibles para que no itere por todas las entidades del nivel aun las no visibles.
//        return nivel.getEntidades();
//    }


    //Esto tendria que devolver una lista de entidades con las que colisiona, probablemente deberia devolver dos listas,
    //una de entidades que puede atravesar (ejemplo anillos) y otra lista de entidades "duras" como el piso. O solo las
    //que no puede atravesar.
    /**
     * Devuelve la primera entidad de la lista de entidades que entidadViva choca
     */
    public Entidad getEntidadChocada(EntidadViva entidadViva, List<Entidad> entidadesConLasQueChocar) {

        boolean sePuedenAtravesar = true;
        Entidad entidadChocada = null;

        for (Entidad e : entidadesConLasQueChocar){

            if (entidadViva.getHitBox().intersects(e.getHitBox()) && e != entidadViva) {
                VisitorDeColisiones visitorDeEntidadViva = entidadViva.getVisitorDeColisiones();
                if (!e.aceptar(visitorDeEntidadViva) && sePuedenAtravesar){
                    entidadChocada = e;
                    sePuedenAtravesar = false;
                }
            }

        }

        return entidadChocada;

    }

    public Rectangle getHitBoxMasCercaDeEntidadChocada(Rectangle oldHitBox, Rectangle newHitBox, Rectangle hitBoxDeEntidadChocada) {
        //hay que acercar la newHitBox a la oldHitBox hasta que la newHitBox no choque con la hitBoxDeEntidadChocada.
        //La oldHitBox no deberia chocar con la hitBoxDeEntidadChocada
        if (!oldHitBox.intersects(hitBoxDeEntidadChocada)){
            Rectangle posibleHitBox = new Rectangle(newHitBox);
            int moduloDeVelDeAcercamiento = 2;
            Point vectorDistancia = new Point(oldHitBox.x - posibleHitBox.x, oldHitBox.y - posibleHitBox.y);
            double moduloDeDistancia = Math.sqrt( vectorDistancia.x*vectorDistancia.x + vectorDistancia.y* vectorDistancia.y );
            Point vectorVelDeAcercamiento = new Point( (int)(vectorDistancia.x*moduloDeVelDeAcercamiento/moduloDeDistancia), (int)(vectorDistancia.y*moduloDeVelDeAcercamiento/moduloDeDistancia) );

            int cantPosibleDeIntentos = (int) ((moduloDeDistancia/moduloDeVelDeAcercamiento)*1.1);
            int cantIntentos = 0;
            while (posibleHitBox.intersects(hitBoxDeEntidadChocada) && cantIntentos++ < cantPosibleDeIntentos){
                posibleHitBox.translate(vectorVelDeAcercamiento.x, vectorVelDeAcercamiento.y);
            }
            return posibleHitBox;
        } else {
            return oldHitBox;
        }
    }

}
