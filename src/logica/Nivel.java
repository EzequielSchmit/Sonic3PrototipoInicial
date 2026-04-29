package logica;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Nivel {
    private List<Entidad> entidades;
    private Sonic sonic;
    public Nivel(){
        entidades = new ArrayList<>();
        sonic = new Sonic(new Point(200,200), new Dimension(47,60));
        entidades.add(sonic);
    }

    public void actualizar() {
        for (Entidad entidad : entidades){
            entidad.actualizar();
        }
    }

    public List<Entidad> getEntidades() {
        return entidades;
    }

    public Sonic getSonic() {
        return sonic;
    }
}
