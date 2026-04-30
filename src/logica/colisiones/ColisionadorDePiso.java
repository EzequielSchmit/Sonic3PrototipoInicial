package logica.colisiones;

import logica.Piso;
import logica.Sonic;

public class ColisionadorDePiso implements VisitorDeColisiones {

    private Piso piso;

    public ColisionadorDePiso(Piso piso){
        this.piso = piso;
    }

    @Override
    public boolean chocarCon(Sonic s) { return false; }

    @Override
    public boolean chocarCon(Piso p) { return false; }

}
