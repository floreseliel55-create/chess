package com.chess;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


/**
 * Punto de entrada: crea la partida, la vista y el controlador y los conecta.
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        var javaVersion = SystemInfo.javaVersion();
        var javafxVersion = SystemInfo.javafxVersion();

        var label = new Label("Hello, Chesser" + javafxVersion + ", running on Java with JavaFX " + javaVersion + ".");
        var button = new Button("hello world");
        var root = new StackPane(label, button);
        var scene = new Scene(root, 720, 480);
        button.setText("Say 'Hello World'");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}