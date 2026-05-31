package logica.colisiones;

import logica.Piso;
import logica.Sonic;

//Ahora me doy cuenta que esta clase se puede eliminar, en realidad solo se necesita una implementacion del visitor
//de Colisiones por cada clase que implemente la interfaz Colisionable.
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
