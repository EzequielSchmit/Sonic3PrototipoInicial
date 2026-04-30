import grafica.Ventana;
import logica.AccionDeMovimiento;
import logica.Nivel;
import logica.Sonic;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

void main() {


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
            //para evitar bug de apretar multiples teclas a la vez y ejecutar cuando se suelta una tecla que no es la ultima que se apretó.
            if (e.getKeyCode() == lastKeyPressed){
                sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.ESTATICO);
            }
        }
    });

}
