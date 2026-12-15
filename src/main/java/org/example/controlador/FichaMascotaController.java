package org.example.controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.modelo.Mascota;
import org.example.modelo.Visita;
import org.example.datos.ClinicaEnMemoria;

public class FichaMascotaController {
    @FXML private Label nombreEspecie;
    @FXML private Label nacimiento;
    @FXML private Label dueno;
    @FXML private Label telefono;
    @FXML private Label identificador;
    @FXML private Label ultimaVisita;
    @FXML private Label totalMascota;
    @FXML private TableView<Visita> tablaVisitas;
    @FXML private TableColumn<Visita, String> colFecha;
    @FXML private TableColumn<Visita, String> colMotivo;
    @FXML private TableColumn<Visita, String> colImporte;


    private Mascota mascota;
    private ClinicaEnMemoria clinica;
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML
    private void initialize() {
        // La tabla muestra texto, pero cada visita conserva su fecha e importe originales.
        colFecha.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getFecha().format(formato)));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colImporte.setCellValueFactory(fila -> new SimpleStringProperty(euros(fila.getValue().getImporte())));
        tablaVisitas.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
    }

    public void setDatos(ClinicaEnMemoria clinica, Mascota mascota) {
        this.mascota = mascota;
        this.clinica = clinica;
        nombreEspecie.setText(mascota.getNombre() + " · " + mascota.getEspecie());
        identificador.setText("ID: " + mascota.getId());
        dueno.setText("Dueño: " + mascota.getNombreDueno());
        String numero = mascota.getTelefonoDueno();
        if (numero == null || numero.isBlank()) {
            numero = "Sin indicar";
        }
        telefono.setText("Teléfono: " + numero);
        nacimiento.setText("Nacimiento: " + mostrarFecha(mascota.getFechaNacimiento(), "Sin indicar"));
        tablaVisitas.setItems(mascota.getVisitas());
        actualizarResumen();
    }

    private void actualizarResumen() {
        ultimaVisita.setText("Última visita: " + mostrarFecha(mascota.getUltimaVisita(), "Sin visitas"));
        totalMascota.setText("Total mascota: " + euros(clinica.calcularTotalMascota(mascota)));
    }

    private String mostrarFecha(LocalDate fecha, String textoVacio) {
        if (fecha == null) {
            return textoVacio;
        }
        return fecha.format(formato);
    }

    private String euros(double importe) {
        return String.format(Locale.forLanguageTag("es-ES"), "%.2f €", importe);
    }

    @FXML
    private void cerrar() {
        tablaVisitas.getScene().getWindow().hide();
    }
}
