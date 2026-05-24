package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Etiqueta de la ventana principal
        Label titulo = new Label("Ventana principal");

        // Botón que abrirá la ventana secundaria
        Button botonAbrir = new Button("Abrir ventana secundaria");

        // Evento que se ejecuta al pulsar el botón
        botonAbrir.setOnAction(event -> {
            abrirVentanaSecundaria();
        });

        // VBox organiza los elementos de la ventana principal
        VBox root = new VBox(15);
        root.getChildren().addAll(titulo, botonAbrir);

        // Estilo para centrar los elementos
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Creo la escena principal
        Scene scene = new Scene(root, 450, 250);

        // Configuro y muestro la ventana principal
        stage.setTitle("Ejercicio 19 - Ventana principal");
        stage.setScene(scene);
        stage.show();
    }

    // Método encargado de crear y mostrar la ventana secundaria
    private void abrirVentanaSecundaria() {

        // Creo un nuevo Stage para la ventana secundaria
        Stage ventanaSecundaria = new Stage();

        // Mensaje que se mostrará dentro de la ventana secundaria
        Label mensaje = new Label("Esta es una ventana secundaria");

        // Botón para cerrar la ventana secundaria
        Button botonCerrar = new Button("Cerrar");

        // Evento para cerrar la ventana secundaria
        botonCerrar.setOnAction(event -> {
            ventanaSecundaria.close();
        });

        // Organizo los elementos de la ventana secundaria
        VBox rootSecundario = new VBox(15);
        rootSecundario.getChildren().addAll(mensaje, botonCerrar);
        rootSecundario.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Creo la escena de la ventana secundaria
        Scene sceneSecundaria = new Scene(rootSecundario, 350, 180);

        // Configuro la ventana secundaria
        ventanaSecundaria.setTitle("Ventana secundaria");
        ventanaSecundaria.setScene(sceneSecundaria);

        // Hace que la ventana secundaria tenga prioridad sobre la principal
        ventanaSecundaria.initModality(Modality.APPLICATION_MODAL);

        // Muestro la ventana secundaria
        ventanaSecundaria.show();
    }

    public static void main(String[] args) {
        launch();
    }
}