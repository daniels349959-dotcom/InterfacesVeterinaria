package org.example.controlador;

import java.io.IOException;
import java.util.Locale;

import javafx.beans.InvalidationListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.modelo.Mascota;
import org.example.datos.ClinicaEnMemoria;

public class PrincipalController {
    @FXML private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, String> colEspecie;
    @FXML private TableColumn<Mascota, String> colDueno;

    @FXML private TextField buscarNombre;
    @FXML private ComboBox<String> filtroEspecie;

    @FXML private Label resumenEspecies;
    @FXML private Label totalClinica;

    private ClinicaEnMemoria clinica;

    @FXML
    private void initialize() {
        filtroEspecie.getItems().addAll("Todas", "Perro", "Gato", "Conejo");
        filtroEspecie.setValue("Todas");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));
        tablaMascotas.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
    }

    public void setClinica(ClinicaEnMemoria clinica) {
        this.clinica = clinica;
        buscarNombre.textProperty().addListener((propiedad, anterior, nuevo) -> actualizarTabla());
        filtroEspecie.valueProperty().addListener((propiedad, anterior, nuevo) -> actualizarTabla());
        actualizarTabla();
        actualizarResumen();
    }

    private void actualizarResumen() {
        resumenEspecies.setText("Perros: " + clinica.contarPorEspecie("Perro")
                + " · Gatos: " + clinica.contarPorEspecie("Gato")
                + " · Conejos: " + clinica.contarPorEspecie("Conejo"));
        actualizarFacturacion();
    }

    private void actualizarFacturacion() {
        totalClinica.setText(String.format(Locale.forLanguageTag("es-ES"),
                "Total clínica: %.2f €", clinica.calcularTotalClinica()));
    }

    private void mostrarVentana(Scene escena, String titulo) {
        Stage principal = (Stage) tablaMascotas.getScene().getWindow();
        Stage ventana = new Stage();
        ventana.initOwner(principal);
        ventana.initModality(Modality.WINDOW_MODAL);
        ventana.setTitle("Clínica Huellas · " + titulo);
        ventana.getIcons().addAll(principal.getIcons());
        ventana.setScene(escena);
        ventana.showAndWait();
    }

    private Mascota obtenerSeleccion(String titulo) {
        Mascota mascota = tablaMascotas.getSelectionModel().getSelectedItem();
        if (mascota == null) {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.initOwner(tablaMascotas.getScene().getWindow());
            aviso.setTitle(titulo);
            aviso.setHeaderText("Selecciona una mascota de la tabla.");
            aviso.showAndWait();
        }
        return mascota;
    }

    @FXML
    private void nuevaMascota() throws IOException {
        FXMLLoader cargador = new FXMLLoader(getClass().getResource("/org/example/vista/altaMascota.fxml"));
        Scene escena = new Scene(cargador.load());
        AltaMascotaController controlador = cargador.getController();
        controlador.setClinica(clinica);

        mostrarVentana(escena, "Alta de mascota");

        if (controlador.isGuardada()) {
            buscarNombre.clear();
            filtroEspecie.setValue("Todas");
            actualizarTabla();
            actualizarResumen();
        }
    }

    @FXML
    private void abrirFicha() throws IOException {
        Mascota mascota = obtenerSeleccion("Ficha de mascota");
        if (mascota == null) {
            return;
        }

        FXMLLoader cargador = new FXMLLoader(getClass().getResource("/org/example/vista/fichaMascota.fxml"));
        Scene escena = new Scene(cargador.load());
        FichaMascotaController controlador = cargador.getController();
        controlador.setDatos(clinica, mascota);

        // Mientras la ficha está abierta, una visita cambia la facturación de la clínica.
        InvalidationListener cambioVisitas = lista -> actualizarFacturacion();
        mascota.getVisitas().addListener(cambioVisitas);
        mostrarVentana(escena, mascota.getNombre());
        mascota.getVisitas().removeListener(cambioVisitas);
    }

    @FXML
    private void darDeBaja() {
        Mascota mascota = obtenerSeleccion("Baja de mascota");
        if (mascota == null) {
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.initOwner(tablaMascotas.getScene().getWindow());
        confirmacion.setTitle("Baja de mascota");
        confirmacion.setHeaderText("¿Dar de baja a " + mascota.getNombre() + "?");
        confirmacion.setContentText("También se eliminará su historial de visitas.");

        confirmacion.showAndWait();
        if (confirmacion.getResult() == ButtonType.OK) {
            clinica.eliminarMascota(mascota);
            tablaMascotas.getSelectionModel().clearSelection();
            actualizarTabla();
            actualizarResumen();
        }
    }

    private void actualizarTabla() {
        tablaMascotas.setItems(clinica.buscarMascotas(buscarNombre.getText(), filtroEspecie.getValue()));
        tablaMascotas.sort();
    }
}
