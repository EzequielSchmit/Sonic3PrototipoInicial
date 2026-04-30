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

        //lo siguiente está harcodeado pero deberia cargarse desde un CargadorDeNiveles:
        sonic = new Sonic(new Point(200,200), new Dimension(47,60));
        Piso piso1 = new Piso(new Point(100, 280));
        Piso piso2 = new Piso(new Point(180, 280));
        Piso piso3 = new Piso(new Point(260, 280));
        Piso piso4 = new Piso(new Point(340, 280));

        addEntidad(sonic);
        addEntidad(piso1);
        addEntidad(piso2);
        addEntidad(piso3);
        addEntidad(piso4);

    }

    public void actualizar() {
        List<Entidad> entidadesConLasQueChocar = new ArrayList<>();
        for (Entidad e : entidades)
            entidadesConLasQueChocar.add(e);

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
                if (velY > 0) {
                    entidadViva.setPosition(entidadViva.getPosition().x, entidadChocadaEnY.getPosition().y - entidadViva.getDimension().height);
                    entidadViva.setAccionDeMovimientoEnY(AccionDeMovimiento.ESTATICO);
                } else if (velY < 0){
                    entidadViva.setPosition(entidadViva.getPosition().x,entidadChocadaEnY.getPosition().y + entidadChocadaEnY.getDimension().height);
                } else {
                    entidadViva.setPosition(posicionAntesDeColisionar.x, posicionAntesDeColisionar.y);
                }
                entidadViva.setVelocity(entidadViva.getVelocity().x, 0);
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
