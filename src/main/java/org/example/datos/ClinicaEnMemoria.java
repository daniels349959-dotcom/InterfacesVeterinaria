package org.example.datos;

import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.modelo.Mascota;
import org.example.modelo.Visita;

public class ClinicaEnMemoria {
    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private int siguienteIdMascota = 1;
    private int siguienteIdVisita = 1;

    public ClinicaEnMemoria() {
        Mascota luna = registrarMascota("Luna", "Perro", LocalDate.of(2025, 3, 26), "Daniel García", "600000001");
        Mascota rocky = registrarMascota("Rocky", "Perro", LocalDate.of(2020, 7, 9), "Eva Martín", "600000002");
        Mascota simba = registrarMascota("Simba", "Gato", LocalDate.of(2022, 4, 5), "Luis Pérez", "600000003");
        registrarMascota("Nala", "Gato", LocalDate.of(2023, 9, 17), "Marta Ruiz", "600000004");
        registrarMascota("Tambor", "Conejo", LocalDate.of(2024, 1, 21), "Ana López", "600000005");
        registrarMascota("Copito", "Conejo", LocalDate.of(2025, 6, 8), "Pablo Gil", "600000006");

        agregarVisita(luna, LocalDate.of(2026, 11, 14), "Revisión", 35);
        agregarVisita(rocky, LocalDate.of(2026, 5, 3), "Vacunación", 25);
        agregarVisita(rocky, LocalDate.of(2026, 10, 8), "Consulta", 40);
        agregarVisita(simba, LocalDate.of(2026, 9, 12), "Desparasitación", 20.50);
    }

    public ObservableList<Mascota> buscarMascotas(String nombre, String especie) {
        ObservableList<Mascota> resultado = FXCollections.observableArrayList();
        String texto = nombre.trim().toLowerCase();

        for (Mascota mascota : mascotas) {
            boolean coincideNombre = mascota.getNombre().toLowerCase().contains(texto);
            boolean coincideEspecie = "Todas".equals(especie) || mascota.getEspecie().equals(especie);
            if (coincideNombre && coincideEspecie) {
                resultado.add(mascota);
            }
        }
        return resultado;
    }

    public Mascota registrarMascota(String nombre, String especie, LocalDate nacimiento,
                                 String dueno, String telefono) {
        if (nombre.isBlank() || especie == null || especie.isBlank() || dueno.isBlank()) {
            throw new IllegalArgumentException("Completa el nombre, la especie y el dueño.");
        }
        if (!soloDigitos(telefono)) {
            throw new IllegalArgumentException("El teléfono solo admite números.");
        }
        if (nacimiento != null && nacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura.");
        }
        Mascota mascota = new Mascota(siguienteIdMascota, nombre.trim(), especie, nacimiento,
                dueno.trim(), telefono);
        siguienteIdMascota++;
        mascotas.add(mascota);
        return mascota;
    }

    public void eliminarMascota(Mascota mascota) {
        mascotas.remove(mascota);
    }

    public int contarPorEspecie(String especie) {
        int cantidad = 0;
        for (Mascota mascota : mascotas) {
            if (mascota.getEspecie().equals(especie)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public void registrarVisita(Mascota mascota, LocalDate fecha, String motivo, String textoImporte) {
        if (fecha == null || fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Selecciona la fecha de hoy o una anterior.");
        }
        LocalDate nacimiento = mascota.getFechaNacimiento();
        if (nacimiento != null && fecha.isBefore(nacimiento)) {
            throw new IllegalArgumentException("La visita no puede ser anterior al nacimiento.");
        }
        if (motivo.isBlank()) {
            throw new IllegalArgumentException("Escribe el motivo de la visita.");
        }

        double importe = convertirImporte(textoImporte);
        if (!Double.isFinite(calcularTotalClinica() + importe)) {
            throw new IllegalArgumentException("El importe supera el límite de facturación.");
        }
        agregarVisita(mascota, fecha, motivo.trim(), importe);
    }

    private void agregarVisita(Mascota mascota, LocalDate fecha, String motivo, double importe) {
        Visita visita = new Visita(siguienteIdVisita, fecha, motivo, importe);
        siguienteIdVisita++;
        mascota.getVisitas().add(visita);
    }

    public boolean soloDigitos(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (caracter < '0' || caracter > '9') {
                return false;
            }
        }
        return true;
    }

    private double convertirImporte(String textoImporte) {
        String texto = textoImporte.trim().replace(',', '.');
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("Escribe el importe de la visita.");
        }
        int punto = texto.indexOf('.');
        if (punto >= 0) {
            int decimales = texto.length() - punto - 1;
            if (punto == 0 || decimales < 1 || decimales > 2 || punto != texto.lastIndexOf('.')) {
                throw new IllegalArgumentException("Utiliza un importe como 35 o 35,50.");
            }
        }
        if (!soloDigitos(texto.replace(".", ""))) {
            throw new IllegalArgumentException("Introduce un importe no negativo, sin letras ni símbolos.");
        }

        double importe = Double.parseDouble(texto);
        if (!Double.isFinite(importe)) {
            throw new IllegalArgumentException("El importe es demasiado grande.");
        }
        return importe;
    }

    public double calcularTotalMascota(Mascota mascota) {
        double total = 0;
        for (Visita visita : mascota.getVisitas()) {
            total += visita.getImporte();
        }
        return total;
    }

    public double calcularTotalClinica() {
        double total = 0;
        for (Mascota mascota : mascotas) {
            total += calcularTotalMascota(mascota);
        }
        return total;
    }
}
