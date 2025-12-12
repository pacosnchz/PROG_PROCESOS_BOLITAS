package ej1A;

import javafx.application.Platform;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


public class HiloPunto extends Thread {

    private double alto;
    private double ancho;
    private GraphicsContext gc;
    private Color color;
    private boolean activo = true;

    /**
     * Constructor del hilo.
     *
     * @param alto  Altura máxima del área de dibujo.
     * @param ancho Ancho máximo del área de dibujo.
     * @param gc    Contexto gráfico del Canvas donde se pintarán los puntos.
     * @param color Color del círculo que dibujará este hilo.
     */
    public HiloPunto(double alto, double ancho, GraphicsContext gc, Color color) {
        this.alto = alto;
        this.ancho = ancho;
        this.gc = gc;
        this.color = color;
    }

    @Override
    public void run() {
        while (activo) {

            // Coordenadas aleatorias dentro del lienzo
            double x = Math.random() * ancho;
            double y = Math.random() * alto;

            // Tamaño del punto (fijo)
            double size = 15;

            // Dibujo delegado al hilo de JavaFX
            Platform.runLater(() -> {
                gc.setFill(color);
                gc.fillOval(x, y, size, size);
            });

            // Breve pausa para controlar la frecuencia de dibujo
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Hilo terminado.");
    }

    //Solicita la detención del hilo.

     //Cambia la bandera de control para que el bucle principal finalice y el hilo pueda cerrar su ejecución de forma natural.

    public void detener() {
        activo = false;
    }
}
