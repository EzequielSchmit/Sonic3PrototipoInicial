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
        Piso piso1 = new Piso(new Point(200, 280));
        Piso piso2 = new Piso(new Point(300, 260));
        Piso piso3 = new Piso(new Point(400, 360));
        Piso piso4 = new Piso(new Point(100, 310));

        addEntidad(sonic);
        addEntidad(piso1);
        addEntidad(piso2);
        addEntidad(piso3);
        addEntidad(piso4);

    }

    public void actualizar() {
        for (Entidad entidadNoViva : entidadesNoVivas) {
            entidadNoViva.actualizar();
        }
        List<Entidad> entidadesConLasQueChocar = new ArrayList<>();
        for (Entidad e : entidades)
            entidadesConLasQueChocar.add(e);

        for (EntidadViva entidadViva : entidadesVivas){
            entidadesConLasQueChocar.remove(entidadViva);
//            Entidad copiaAntesDeActualizar = entidad.clone();
            Rectangle hitBoxAntesDeActualizar = new Rectangle(entidadViva.hitBox);
            entidadViva.actualizar();
            Entidad entidadChocada = gestorDeColisiones.getEntidadChocada(entidadViva, entidadesConLasQueChocar);
            boolean pudoAtravesarLoQueChoco = entidadChocada == null;
            if (!pudoAtravesarLoQueChoco){
                Rectangle hitBoxDeEntidadChocada = entidadChocada.getHitBox();
                Rectangle hitBoxMasCercaDeEntidadChocada = gestorDeColisiones.getHitBoxMasCercaDeEntidadChocada(hitBoxAntesDeActualizar, entidadViva.getHitBox(), hitBoxDeEntidadChocada);
                entidadViva.setPosition(hitBoxMasCercaDeEntidadChocada.x, hitBoxMasCercaDeEntidadChocada.y);
//                entidadViva.setPosition(hitBoxAntesDeActualizar.x, hitBoxAntesDeActualizar.y);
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
