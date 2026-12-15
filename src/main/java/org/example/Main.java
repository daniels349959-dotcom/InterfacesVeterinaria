package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage ventana) throws IOException {
        FXMLLoader cargador = new FXMLLoader(Main.class.getResource("vista/principal.fxml"));
        ventana.setScene(new Scene(cargador.load()));
        ventana.setTitle("Clínica Huellas");
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}