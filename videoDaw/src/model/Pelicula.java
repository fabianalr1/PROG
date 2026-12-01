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

    // Formato para mostrar la fecha y hora del alquiler
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Pelicula(String cod, String titulo, Genero genero,
                    LocalDate fechaRegistro) {
        this.cod = cod;
        this.titulo = titulo;
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;
        this.fechaBaja = null;
        this.fechaAlquiler = null;
        this.isAlquilada = false;
    }

    // GETTERS: permiten consultar los atributos privados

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
        return this.fechaAlquiler;
    }

    // Devuelve true si está alquilada y false si está disponible
    public boolean isAlquilada() {
        return this.isAlquilada;
    }

    // alquilar pelicula

//    public boolean alquilar() {
//
//        // Comprobamos que no esté alquilada ni dada de baja
//        if (this.isAlquilada || this.fechaBaja != null) {
//            return false;
//        }
//
//        // Cambiamos su estado a alquilada
//        this.isAlquilada = true;
//
//        // Guardamos la fecha y hora actual del alquiler
//        this.fechaAlquiler = LocalDateTime.now();
//
//        return true;
//    }

//    // devolver pelicula
//
//    public boolean devolver() {
//
//        // Comprobamos que la película esté alquilada
//        if (!this.isAlquilada) {
//            return false;
//        }
//
//        // Cambiamos su estado a disponible
//        this.isAlquilada = false;
//
//        // Eliminamos la fecha del alquiler porque ya se ha devuelto
//        this.fechaAlquiler = null;
//
//        return true;
//    }

//    // Metodo bar de baja a pelicula
//
//    public boolean darBaja() {
//
//        // No podemos dar de baja una película que esté alquilada
//        // ni una que ya esté dada de baja
//        if (this.isAlquilada || this.fechaBaja != null) {
//            return false;
//        }
//
//        // Guardamos la fecha actual como fecha de baja
//        this.fechaBaja = LocalDate.now();
//
//        return true;
//    }

    // Mostrar información de película

    public String mostrarInfoPelicula() {

        // Devolvemos la información utilizando el metodo toString
        return this.toString();
    }

    // Mostrar toda información película

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Código: ").append(cod).append("\n");
        sb.append("Titulo: ").append(titulo).append("\n");
        sb.append("Genero: ").append(genero).append("\n");
        sb.append("FechaRegistro: ").append(fechaRegistro).append("\n");

        if (fechaBaja == null) {
            sb.append("Fecha baja: no esta dada de baja \n");
        } else {
            sb.append("Fecha Baja: ").append(this.fechaBaja).append("\n");
        }

        if (fechaAlquiler == null) {
            sb.append("Fecha alquiler: No esta alquilada \n");
        } else {
            sb.append("Fecha Alquiler: ").append(this.fechaAlquiler.format(dtf))
                    .append("\n");
        }
        sb.append("Esta alquilada?: ").append(isAlquilada).append("\n");

        return sb.toString();
    }

    public boolean devolver() {
        return false;
    }

    public boolean alquilar() {
        return false;
    }
    public boolean darBaja(){
        return false;
    }
}