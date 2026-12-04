package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pelicula {

    private final String cod;
    private String titulo;
    private Genero genero;
    private LocalDate fechaRegistro;
    private LocalDate fechaBaja;
    private LocalDateTime fechaAlquiler;
    private boolean isAlquilada;
    private static int codContador = 1;

    private final DateTimeFormatter dtf =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // Constructor: crea una película nueva.
    public Pelicula(String cod, String titulo, Genero genero,
                    LocalDate fechaRegistro) {

        this.cod = String.format("P-%04d" , ++codContador);
        this.titulo = titulo;
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;
        this.fechaBaja = null;
        this.fechaAlquiler = null;
        this.isAlquilada = false;
    }

    // Getters.
    public String getCod() {
        return this.cod;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public Genero getGenero() {
        return this.genero;
    }

    public LocalDate getFechaRegistro() {
        return this.fechaRegistro;
    }

    public LocalDate getFechaBaja() {
        return this.fechaBaja;
    }

    public LocalDateTime getFechaAlquiler() {
        return fechaAlquiler;
    }

    public boolean isAlquilada() {
        return isAlquilada;
    }

    // Setters para que VideoDaw pueda gestionar la película.
    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setFechaAlquiler(LocalDateTime fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public void setAlquilada(boolean alquilada) {
        this.isAlquilada = alquilada;
    }

    // Muestra toda la información de la película.
    public String mostrarInfoPelicula() {
        return this.toString();
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("Código: ").append(cod);
        sb.append("\nTítulo: ").append(titulo);
        sb.append("\nGénero: ").append(genero);
        sb.append("\nFecha de registro: ").append(fechaRegistro);
        sb.append("\nFecha de baja: ").append(fechaBaja);

        if (fechaAlquiler != null) {
            sb.append("\nFecha de alquiler: ")
                    .append(fechaAlquiler.format(dtf));
        } else {
            sb.append("\nFecha de alquiler: No alquilada");
        }

        sb.append("\n¿Está alquilada?: ").append(isAlquilada);

        return sb.toString();
    }
}