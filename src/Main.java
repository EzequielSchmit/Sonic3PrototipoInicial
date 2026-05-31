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
//    ventana.addKeyListener(new KeyAdapter() {
//        boolean[] teclas = new boolean[256];
//
//        @Override
//        public void keyPressed(KeyEvent e) {
//            if (e.getKeyCode() < 256) {
//                teclas[e.getKeyCode()] = true; // Encendemos el interruptor de esa tecla
//            }
//            actualizarMovimiento();
//        }
//
//        @Override
//        public void keyReleased(KeyEvent e) {
//            if (e.getKeyCode() < 256) {
//                teclas[e.getKeyCode()] = false; // Apagamos el interruptor
//            }
//            actualizarMovimiento();
//        }
//
//        // Este método centraliza la lógica y soluciona todos los tirones
//        private void actualizarMovimiento() {
//            // Movimiento Horizontal
//            if (teclas[KeyEvent.VK_A] && !teclas[KeyEvent.VK_D]) {
//                sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.IZQUIERDA);
//            } else if (teclas[KeyEvent.VK_D] && !teclas[KeyEvent.VK_A]) {
//                sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.DERECHA);
//            } else {
//                // Solo se queda quieto si no aprieto ninguna, o si aprieto las dos a la vez
//                sonic.setAccionDeMovimientoEnX(AccionDeMovimiento.ESTATICO);
//            }
//
//            // Movimiento Vertical (Salto)
//            if (teclas[KeyEvent.VK_W]) {
//                sonic.setAccionDeMovimientoEnY(AccionDeMovimiento.SALTO);
//            }
//        }
//    });

}
