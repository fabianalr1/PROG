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
    private static int numSocio = 1;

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
        this.codSocio = String.format("S-%4d" , ++numSocio);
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
        sb.append("Películas alquiladas por ").append(this.nombre).append(":\n");
        if (this.peliculasAlquiladas.length == 0) {
            sb.append("No tiene películas alquiladas.");
        } else {
            for (Pelicula p : this.peliculasAlquiladas) {
                sb.append(p.mostrarInfoPelicula()).append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("DNI: ").append(this.DNI).append("\n");
        sb.append("Nombre: ").append(this.nombre).append("\n");;
        sb.append("Código de socio: ").append(this.codSocio).append("\n");;
        sb.append("Dirección: ").append(this.direccion).append("\n");;
        sb.append("Fecha de nacimiento: ").append(this.fechaNacimiento).append("\n");;
        sb.append("Fecha de baja: ").append(this.fechaBaja).append("\n");;
        sb.append("Películas alquiladas: ")
                .append(Arrays.toString(this.peliculasAlquiladas)).append("\n");;

        return sb.toString();
    }

    private void aumentarPelicula(){
        Pelicula [] pelisAux = new Pelicula[this.peliculasAlquiladas.length * 2];
        for (int i = 0; i < this.peliculasAlquiladas.length; i++){
            pelisAux[i] = this.peliculasAlquiladas[i];
        }
        this.peliculasAlquiladas = pelisAux;
    }
}