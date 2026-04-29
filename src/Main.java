import grafica.Ventana;
import logica.AccionDeMovimiento;
import logica.Nivel;
import logica.Sonic;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    Nivel nivel = new Nivel();
    Ventana ventana = new Ventana(nivel);
    Sonic sonic = nivel.getSonic();
    ventana.addKeyListener(new KeyAdapter() {

        int lastKeyPressed = -1;

        @Override
        public void keyPressed(KeyEvent e) {
            lastKeyPressed = e.getKeyCode();
            if (e.getKeyCode() == KeyEvent.VK_A){
                sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.IZQUIERDA);
            } else if (e.getKeyCode() == KeyEvent.VK_D){
                sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.DERECHA);
            } else if (e.getKeyCode() == KeyEvent.VK_W){
                //if (sonic.puedeSaltar()) //ya que podria estar cayendo. Revisar donde deberia hacerse este chequeo. Probablemente dentro de Sonic
                sonic.setAccionDeMovimientoEnY(AccionDeMovimiento.SALTO);
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            if (e.getKeyCode() == lastKeyPressed){
                sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.ESTATICO);
            }
        }
    });

}
