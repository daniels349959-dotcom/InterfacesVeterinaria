package org.example.modelo;

import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Mascota {
    private final int id;
    private final String nombre;
    private final String especie;
    private final LocalDate fechaNacimiento;
    private final String nombreDueno;
    private final String telefonoDueno;
    private final ObservableList<Visita> visitas = FXCollections.observableArrayList();

    public Mascota(int id, String nombre, String especie, LocalDate fechaNacimiento,
                   String nombreDueno, String telefonoDueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public String getTelefonoDueno() {
        return telefonoDueno;
    }

    public ObservableList<Visita> getVisitas() {
        return visitas;
    }

    // Las visitas pueden registrarse en un orden distinto al de sus fechas.
    public LocalDate getUltimaVisita() {
        LocalDate ultimaVisita = null;
        for (Visita visita : visitas) {
            if (ultimaVisita == null || visita.getFecha().isAfter(ultimaVisita)) {
                ultimaVisita = visita.getFecha();
            }
        }
        return ultimaVisita;
    }
}
