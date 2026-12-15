package org.example.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import org.example.datos.ClinicaEnMemoria;

public class AltaMascotaController {
    @FXML private TextField nombre;
    @FXML private ComboBox<String> especie;
    @FXML private DatePicker nacimiento;
    @FXML private TextField dueno;
    @FXML private TextField telefono;

    private ClinicaEnMemoria clinica;
    private boolean guardada;

    @FXML
    private void initialize() {
        especie.getItems().addAll("Perro", "Gato", "Conejo");
    }

    public void setClinica(ClinicaEnMemoria clinica) {
        this.clinica = clinica;
        telefono.textProperty().addListener((propiedad, anterior, nuevo) -> {
            if (!clinica.soloDigitos(nuevo)) {
                telefono.setText(anterior);
            }
        });
    }

    public boolean isGuardada() {
        return guardada;
    }

    @FXML
    private void limpiarFecha() {
        nacimiento.setValue(null);
    }

    @FXML
    private void guardar() {
        try {
            clinica.registrarMascota(nombre.getText(), especie.getValue(), nacimiento.getValue(),
                    dueno.getText(), telefono.getText());
            guardada = true;
            cerrar();
        } catch (IllegalArgumentException error) {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.initOwner(nombre.getScene().getWindow());
            aviso.setTitle("Alta de mascota");
            aviso.setHeaderText(error.getMessage());
            aviso.showAndWait();
        }
    }

    @FXML
    private void cerrar() {
        nombre.getScene().getWindow().hide();
    }
}
