package grafica;

import logica.Entidad;
import logica.Nivel;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class Renderizador extends JPanel {

    //List<Sprite> sprites; //1era version
    Map<Entidad,Sprite> mapaDeSprites; //2da version
    Nivel nivel;

    public Renderizador(Nivel nivel, int width, int height){
        this.nivel = nivel;
        //sprites = new ArrayList<>();
        mapaDeSprites = new HashMap<>();

        setPreferredSize(new Dimension(width, height));
        setLayout(null);
        setVisible(true);
        setBackground(new Color(255,255, 255));

        actualizarListaEntidadesRenderizadas();
    }

    public void actualizarListaEntidadesRenderizadas(){

        List<Entidad> listaDeEntidadesActualizada = nivel.getEntidades();
        List<Sprite> spritesAEliminar = getSprites().stream().filter( sprite -> !listaDeEntidadesActualizada.contains(sprite.getEntidad()) ).toList();

        //eliminar Sprites del panel y del mapeo
        for (Sprite s : spritesAEliminar){
            remove(s);
            mapaDeSprites.remove(s.getEntidad());
        }

        for (Entidad e : listaDeEntidadesActualizada){
            addToRenderer(e);
        }

    }

    public void actualizarSprites(){
        for (Sprite s : getSprites()){
            Entidad e = s.getEntidad();
            s.setBounds(new Rectangle(e.getPosition(), e.getDimension()));
        }
    }

    public void addToRenderer(Entidad entidad){

        //boolean tieneSpriteRelacionado = sprites.stream().filter(sprite -> sprite.getEntidad() == entidad).count() > 0;
        boolean tieneSpriteRelacionado = mapaDeSprites.containsKey(entidad);
        if (!tieneSpriteRelacionado){
            Sprite newSprite = new Sprite(entidad, "assets/images/"+entidad.getNombreIcono());
            //sprites.add(newSprite);
            mapaDeSprites.put(entidad, newSprite);
            add(newSprite);
        }
    }

    public List<Sprite> getSprites() {
        //return sprites;
        return mapaDeSprites.values().stream().toList();
    }

}
