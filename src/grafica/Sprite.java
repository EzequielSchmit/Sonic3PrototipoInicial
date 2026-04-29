package grafica;

import logica.Entidad;

import javax.swing.*;
import java.awt.*;

public class Sprite extends JLabel {

    private Entidad entidad;

    public Sprite(Entidad entidad, String ruta) {
        this.entidad = entidad;
        ImageIcon originalIcon = new ImageIcon(ruta);
        Image scaledImage = originalIcon.getImage().getScaledInstance(
                entidad.getDimension().width,
                entidad.getDimension().height,
                Image.SCALE_SMOOTH
        );
        setLocation(entidad.getPosition());
        setSize(entidad.getDimension());
        this.setIcon(new ImageIcon(scaledImage));
        this.setOpaque(true);
        this.setBackground(Color.RED);
    }

    public Entidad getEntidad() {
        return entidad;
    }

}
