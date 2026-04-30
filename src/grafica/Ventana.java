package grafica;

import logica.Entidad;
import logica.Nivel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana extends JFrame {
    Renderizador renderizador;
    public Ventana(Nivel nivel) {
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        renderizador = new Renderizador(nivel, 400, 400);

        add(renderizador, BorderLayout.CENTER);

        Timer timer = new Timer(25, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nivel.actualizar();
                renderizador.actualizarSprites();
                renderizador.repaint();
            }
        });

        timer.start();

        setVisible(true);
    }
}
