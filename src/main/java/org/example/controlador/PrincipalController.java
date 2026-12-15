package org.example.controlador;


import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.modelo.Mascota;
import org.example.datos.ClinicaEnMemoria;

public class PrincipalController {
    @FXML private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, String> colEspecie;
    @FXML private TableColumn<Mascota, String> colDueno;



    private ClinicaEnMemoria clinica;

    @FXML
    private void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));
        tablaMascotas.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
    }

    public void setClinica(ClinicaEnMemoria clinica) {
        this.clinica = clinica;
        actualizarTabla();
    }

    private void actualizarTabla() {
        tablaMascotas.setItems(clinica.obtenerMascotas());
        tablaMascotas.sort();
    }
}
