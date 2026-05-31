package control;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GestorDeTeclado implements KeyListener {

    private boolean[] teclas = new boolean[256];

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() < 256) {
            teclas[e.getKeyCode()] = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() < 256) {
            teclas[e.getKeyCode()] = false;
        }
    }

    //Métodos para que el juego consulte el estado:

    public boolean isIzquierda() {
        return teclas[KeyEvent.VK_A];
    }

    public boolean isDerecha() {
        return teclas[KeyEvent.VK_D];
    }

    public boolean isSalto() {
        return teclas[KeyEvent.VK_W];
    }
}