package model;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;

public class Cliente {

    private final String DNI;
    private final String nombre;
    private String codSocio;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaBaja;
    private Pelicula[] peliculasAlquiladas;

    // Constructor.
    public Cliente(String DNI, String nombre, String codSocio,
                   String direccion, LocalDate fechaNacimiento) {

        if (DNI == null || !DNI.matches("[0-9]{8}[A-Za-z]")) {
            throw new IllegalArgumentException("DNI no válido");
        }

        if (fechaNacimiento == null ||
                Period.between(fechaNacimiento, LocalDate.now()).getYears() < 18) {
            throw new IllegalArgumentException("El cliente debe ser mayor de edad");
        }

        this.DNI = DNI;
        this.nombre = nombre;
        this.codSocio = codSocio;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaBaja = null;
        this.peliculasAlquiladas = new Pelicula[0];
    }

    // Getters.
    public String getDNI() {
        return DNI;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodSocio() {
        return codSocio;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public Pelicula[] getPeliculasAlquiladas() {
        return Arrays.copyOf(peliculasAlquiladas,
                peliculasAlquiladas.length);
    }

    // Setters utilizados por VideoDaw.
    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setPeliculasAlquiladas(Pelicula[] peliculasAlquiladas) {
        this.peliculasAlquiladas = Arrays.copyOf(
                peliculasAlquiladas, peliculasAlquiladas.length);
    }

    // Muestra la información general del cliente.
    public String mostrarInfoCliente() {
        return this.toString();
    }

    // Muestra las películas que tiene alquiladas.
    public String mostrarPeliculasAlquiladas() {

        StringBuilder sb = new StringBuilder();

        sb.append("Películas alquiladas por ").append(nombre).append(":\n");

        if (peliculasAlquiladas.length == 0) {
            sb.append("No tiene películas alquiladas.");
        } else {
            for (Pelicula p : peliculasAlquiladas) {
                sb.append(p.mostrarInfoPelicula()).append("\n");
            }
        }

        return sb.toString();
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("DNI: ").append(DNI);
        sb.append("\nNombre: ").append(nombre);
        sb.append("\nCódigo de socio: ").append(codSocio);
        sb.append("\nDirección: ").append(direccion);
        sb.append("\nFecha de nacimiento: ").append(fechaNacimiento);
        sb.append("\nFecha de baja: ").append(fechaBaja);
        sb.append("\nPelículas alquiladas: ")
                .append(Arrays.toString(peliculasAlquiladas));

        return sb.toString();
    }
}