package ej1B;

import javafx.application.Platform;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


public class HiloBolita extends Thread {

    private double x;
    private double y;
    private int desplazamiento; // velocidad y dirección del movimiento
    private double ancho;       // ancho del área de movimiento
    private GraphicsContext gc;
    private Color color;

    private boolean activo = true;   // controla el ciclo principal del hilo
    private boolean pausado = false; // permite detener/reanudar la bolita

    /**
     * Constructor del hilo.
     *
     * @param x              posición inicial en el eje X
     * @param y              posición fija en el eje Y (la línea donde se mueve)
     * @param desplazamiento velocidad inicial del movimiento
     * @param gc             contexto gráfico del Canvas
     * @param color          color de la bolita
     * @param ancho          ancho máximo permitido antes del rebote
     */
    public HiloBolita(double x, double y, int desplazamiento, GraphicsContext gc, Color color, double ancho) {
        this.x = x;
        this.y = y;
        this.desplazamiento = desplazamiento;
        this.gc = gc;
        this.color = color;
        this.ancho = ancho;
    }

    @Override
    public void run() {
        while (activo) {

            // Si está en pausa, el hilo no avanza pero sigue vivo
            if (pausado) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                continue;
            }

            // Actualizar posición horizontal
            x += desplazamiento;

            // Rebote al alcanzar cualquiera de los extremos
            if (x <= 0 || x >= ancho - 20) {  // 20 px ≈ anchura del círculo
                desplazamiento *= -1;         // invertir sentido del movimiento
            }

            // Dibujar en el canvas desde el hilo de JavaFX
            Platform.runLater(() -> {
                gc.clearRect(0, y - 1, ancho, 22); // limpiar la franja donde se mueve la bolita
                gc.setFill(color);
                gc.fillOval(x, y, 20, 20);         // dibujar la bolita
            });

            // Ritmo del movimiento (frecuencia de actualización)
            try {
                Thread.sleep(80);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Hilo bolita finalizado");
    }


     // Pausa la bolita sin detener el hilo completamente
    public void pausar() {
        pausado = true;
    }


     //Reanuda el movimiento de la bolita.

    public void reanudar() {
        pausado = false;
    }


     //Solicita la finalización del hilo.
     // El bucle principal terminará de forma natural.

    public void detener() {
        activo = false;
    }
}
