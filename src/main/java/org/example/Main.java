package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.example.controlador.PrincipalController;
import org.example.datos.ClinicaEnMemoria;
import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage ventana) throws IOException {
        FXMLLoader cargador = new FXMLLoader(Main.class.getResource("vista/principal.fxml"));
        ventana.setScene(new Scene(cargador.load()));
        PrincipalController controlador = cargador.getController();
        controlador.setClinica(new ClinicaEnMemoria());
        ventana.setTitle("Clínica Huellas");
        ventana.getIcons().add(new Image(Main.class.getResourceAsStream("imagenes/icono.png")));
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
