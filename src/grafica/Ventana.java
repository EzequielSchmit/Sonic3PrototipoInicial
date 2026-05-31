package grafica;

import control.GestorDeTeclado;
import logica.AccionDeMovimiento;
import logica.Entidad;
import logica.Nivel;
import logica.Sonic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana extends JFrame {
    Renderizador renderizador;
    GestorDeTeclado teclado;

    public Ventana(Nivel nivel) {
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        renderizador = new Renderizador(nivel, 400, 400);
        teclado = new GestorDeTeclado();
        addKeyListener(teclado);
        add(renderizador, BorderLayout.CENTER);

        Timer timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               /*HACER DE OTRA MANERA (ASI ESTA MUY ACOPLADO) Por un lado se debe usar threads, por otro lado
                *probablemente esto vaya en el Main, ya que desde Main se crea la ventana, se podria crear el
                *renderizador, se crea el Juego (y de ahi puedo obtener la referencia al nivel actual, a
                * sonic, etc)*/
                Sonic sonic = renderizador.nivel.getSonic();
                if (teclado.isIzquierda() && !teclado.isDerecha()) {
                    sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.IZQUIERDA);
                } else if (teclado.isDerecha() && !teclado.isIzquierda()) {
                    sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.DERECHA);
                } else {
                    sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.ESTATICO);
                }

                if (teclado.isSalto()) {
                    sonic.setAccionDeMovimientoEnY(AccionDeMovimiento.SALTO);
                }

                nivel.actualizar();
                renderizador.actualizarSprites();
                renderizador.repaint();
            }
        });

        timer.start();

        setVisible(true);
    }

    public Renderizador getRenderizador() {
        return renderizador;
    }
}
