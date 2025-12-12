package ej1A;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.image.Image;

public class MainHiloPunto extends Application {

    // Referencias a los hilos que pintan los puntos en el canvas
    private HiloPunto hilo1, hilo2, hilo3;

    @Override
    public void start(Stage stage) {

        double ancho = 600;
        double alto = 400;

        // Lienzo donde se realizarán los dibujos
        Canvas canvas = new Canvas(ancho, alto);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Contenedor principal con fondo blanco para un estilo limpio
        StackPane root = new StackPane(canvas);
        root.setStyle("-fx-background-color: white;");

        Scene scene = new Scene(root, ancho, alto);

        // Configuración de la ventana
        stage.setTitle("Ejercicio 1A — Pintar bolitas");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("iconoBolitas.png")));
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        // Creación de los tres hilos, cada uno con un color distinto
        hilo1 = new HiloPunto(alto, ancho, gc, Color.BLUE);
        hilo2 = new HiloPunto(alto, ancho, gc, Color.ORANGERED);
        hilo3 = new HiloPunto(alto, ancho, gc, Color.BLACK);

        // Inicio de los hilos de dibujo
        hilo1.start();
        hilo2.start();
        hilo3.start();

        // Al cerrar la ventana se detienen los hilos y se muestra
        // un mensaje en la consola indicando el fin del proceso
        stage.setOnCloseRequest(event -> {
            hilo1.detener();
            hilo2.detener();
            hilo3.detener();
            System.out.println("Fin de proceso...");
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
