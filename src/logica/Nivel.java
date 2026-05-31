package logica;

import logica.colisiones.GestorDeColisiones;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Nivel {
    private List<Entidad> entidades, entidadesNoVivas;
    private List<EntidadViva> entidadesVivas;
    private Sonic sonic;
    private GestorDeColisiones gestorDeColisiones;
    public Nivel(){
        gestorDeColisiones = new GestorDeColisiones();
        entidades = new ArrayList<>();
        entidadesVivas = new ArrayList<>();
        entidadesNoVivas = new ArrayList<>();

        //lo siguiente está harcodeado pero debería cargarse desde un CargadorDeNiveles:
        sonic = new Sonic(new Point(200,200), new Dimension(47,60));
        Piso piso1 = new Piso(new Point(100, 280));
        Piso piso2 = new Piso(new Point(180, 280));
        Piso piso3 = new Piso(new Point(260, 280));
        Piso piso4 = new Piso(new Point(340, 280));
        Piso piso5 = new Piso(new Point(340, 240));
        Piso[] pisos = new Piso[]{
                new Piso(new Point(100, 280)),
                new Piso(new Point(180, 280)),
                new Piso(new Point(260, 280)),
                new Piso(new Point(340, 280)),
                new Piso(new Point(340, 240)),
                new Piso(new Point(120, 180)),
                new Piso(new Point(250, 90)),
                new Piso(new Point(380, 165)),
        };
        EntidadViva otroSonic = new Sonic(new Point(350,80), new Dimension(47, 60)); //no controlado por el jugador xd, para probar en vez de implementar un enemigo
        addEntidad(sonic);
        for (Piso p : pisos)
            addEntidad(p);
//        addEntidad(otroSonic); //descomentá para probar otra entidadViva

    }

    public void actualizar() {
        List<Entidad> entidadesConLasQueChocar = new ArrayList<>();
        for (Entidad e : entidades)
            entidadesConLasQueChocar.add(e);

        for (Entidad e : entidadesNoVivas){
            e.actualizarX();
            e.actualizarY();
        }

        /*
        * Una posible fuente de bugs es que dentro de este "actualizar" se haga el calculo de donde debe reubicarse la
        * entidad viva en caso de que choque con una entidad no atravesable.
        * Lo mejor, quizas, es que se resuelva dentro del visitor de colisiones. Y que sea ahí donde se determine el
        * cuanto se debe mover, en el caso de choque y dependiendo de quien choca a quien, qué es lo que se reubica.
        * Por ejemplo, supongamos que tenemos a sonic y al enemigo e1. Si sonic cae sobre e1, e1 debe morirse. Pero si
        * e1 toca a sonic por el costado, entonces es Sonic el que pierde una vida.
        * Hay otros ejemplos entre entidadesVivas y estructuras móviles (quien mueve a quien? Sonic debe ser empujado
        * por las estructuras moviles, etc, y no depende de la direccion de movimiento de Sonic sino de la direccion de
        * movimiento de la estructura movil).
        *
        * Para recrear un bug, intente hacer que en cada actualizacion del Piso, el piso se mueva 1 px hacia la
        * izquierda.
        * */
        for (EntidadViva entidadViva : entidadesVivas){
            entidadesConLasQueChocar.remove(entidadViva);

            entidadViva.actualizarX();
            Entidad entidadChocadaEnX = gestorDeColisiones.getEntidadChocada(entidadViva, entidadesConLasQueChocar);
            boolean pudoAtravesarLoQueChoco = entidadChocadaEnX == null;
            int velX = entidadViva.getVelocity().x;
            if (!pudoAtravesarLoQueChoco){
                if (velX > 0){
                    entidadViva.setPosition(entidadChocadaEnX.getPosition().x - entidadViva.getDimension().width, entidadViva.getPosition().y);
                } else if (velX < 0) {
                    entidadViva.setPosition(entidadChocadaEnX.getPosition().x + entidadChocadaEnX.getDimension().width, entidadViva.getPosition().y);
                }
                entidadViva.setVelocity(0,entidadViva.getVelocity().y);
            }

            Point posicionAntesDeColisionar = entidadViva.getPosition();
            entidadViva.actualizarY();
            Entidad entidadChocadaEnY = gestorDeColisiones.getEntidadChocada(entidadViva, entidadesConLasQueChocar);
            pudoAtravesarLoQueChoco = entidadChocadaEnY == null;
            int velY = entidadViva.getVelocity().y;
            if (!pudoAtravesarLoQueChoco){
                System.out.println("No pudo atravesar lo que chocó, vel.y="+velY);
                if (velY > 0) {
                    System.out.println("¡Aterricé! Chocqué contra un bloque en la posición: " + entidadChocadaEnY.getPosition());
                    entidadViva.setPosition(entidadViva.getPosition().x, entidadChocadaEnY.getPosition().y - entidadViva.getDimension().height);
                    entidadViva.setAccionDeMovimientoEnY(AccionDeMovimiento.ESTATICO);
                } else if (velY < 0){
                    entidadViva.setPosition(entidadViva.getPosition().x,entidadChocadaEnY.getPosition().y + entidadChocadaEnY.getDimension().height);
                } else {
                    entidadViva.setPosition(posicionAntesDeColisionar.x, posicionAntesDeColisionar.y);
                }
                entidadViva.setVelocity(entidadViva.getVelocity().x, 0);
            } else if (velY > 0 && entidadViva.getAccionY() != AccionDeMovimiento.SALTO) {
                entidadViva.setAccionDeMovimientoEnY(AccionDeMovimiento.CAIDA);
            }

        }

    }

    public void addEntidad(EntidadViva entidadViva){
        entidadesVivas.add(entidadViva);
        entidades.add(entidadViva);
    }

    public void addEntidad(Estructura estructura){
        entidadesNoVivas.add(estructura);
        entidades.add(estructura);
    }

    public List<Entidad> getEntidades() {
        return entidades;
    }

    public Sonic getSonic() {
        return sonic;
    }

    public List<EntidadViva> getEntidadesVivas() {
        return entidadesVivas;
    }
}
