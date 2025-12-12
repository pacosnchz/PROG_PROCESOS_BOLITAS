package ej1B;

import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;



public class MainHiloBolita extends Application {

    private HiloBolita bola1, bola2, bola3;
    private boolean bola1Pausada = false;

    @Override
    public void start(Stage stage) {

        double ancho = 450;
        double alto = 250;

        // Canvas donde las bolitas serán dibujadas por los hilos
        Canvas canvas = new Canvas(ancho, alto);
        GraphicsContext gc = canvas.getGraphicsContext2D();


        //     CONFIGURACIÓN DEL BOTÓN PARAR / REANUDAR

        Button btn = new Button("Parar Bola 1");
        btn.setPrefWidth(180);

        // Estilo base del botón (degradado con los colores del ejercicio)
        String estiloBase =
                "-fx-background-color: linear-gradient(to right, BLUE, ORANGERED);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 30;" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-color: transparent;" +
                        "-fx-cursor: hand;";

        // Estilo al pasar el ratón (más brillante)
        String estiloHover =
                "-fx-background-color: linear-gradient(to right, BLUE, ORANGERED);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 30;" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-color: transparent;" +
                        "-fx-cursor: hand;";

        btn.setStyle(estiloBase);

        // Animación de hover: aumenta ligeramente su tamaño
        ScaleTransition hoverGrow = new ScaleTransition(Duration.millis(150), btn);
        hoverGrow.setToX(1.05);
        hoverGrow.setToY(1.05);

        ScaleTransition hoverShrink = new ScaleTransition(Duration.millis(150), btn);
        hoverShrink.setToX(1.0);
        hoverShrink.setToY(1.0);

        btn.setOnMouseEntered(e -> {
            btn.setStyle(estiloHover);
            hoverGrow.playFromStart();
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(estiloBase);
            hoverShrink.playFromStart();
        });

        // Acción del botón: pausa o reinicia el hilo de la bolita 1
        btn.setOnAction(e -> {
            if (!bola1Pausada) {
                bola1.pausar();
                bola1Pausada = true;
                btn.setText("Reanudar Bola 1");
            } else {
                bola1.reanudar();
                bola1Pausada = false;
                btn.setText("Parar Bola 1");
            }
        });

        //     ESTRUCTURA DEL LAYOUT DE LA VENTANA
        BorderPane root = new BorderPane();
        root.setCenter(new StackPane(canvas));
        root.setStyle("-fx-background-color: white;");

        // Contenedor inferior para centrar el botón
        StackPane bottom = new StackPane(btn);
        bottom.setAlignment(Pos.CENTER);

        // Separación inferior ampliada para evitar que el botón quede pegado al borde
        bottom.setStyle("-fx-padding: 10 10 60 10;");

        root.setBottom(bottom);

        // La escena se hace ligeramente más alta para que el botón "respire"
        Scene scene = new Scene(root, ancho, alto + 80);

        // Configuración de la ventana
        stage.setScene(scene);
        stage.setTitle("Ejercicio 1B — Bolitas en Movimiento");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("iconoBolitas.png")));
        stage.setResizable(false);
        stage.show();

        //     CREACIÓN DE LAS BOLITAS EN DIFERENTES NIVELES
        double y1 = alto * 0.25;
        double y2 = alto * 0.50;
        double y3 = alto * 0.75;

        bola1 = new HiloBolita(10, y1, 4, gc, Color.BLUE, ancho);
        bola2 = new HiloBolita(10, y2, 6, gc, Color.ORANGERED, ancho);
        bola3 = new HiloBolita(10, y3, 3, gc, Color.BLACK, ancho);

        bola1.start();
        bola2.start();
        bola3.start();

        // Finalización controlada de los hilos al cerrar la ventana
        stage.setOnCloseRequest(e -> {
            bola1.detener();
            bola2.detener();
            bola3.detener();
            System.out.println("Fin de proceso...");
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
