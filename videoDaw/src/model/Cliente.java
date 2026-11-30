
package model;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;

public class Cliente {

    // Atributos del cliente
    // final significa que estos datos no se podrán modificar después de crear el cliente.
    private final String DNI;
    private final String nombre;

    // Datos que pueden modificarse
    private String codSocio;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaBaja;

    // Array donde guardamos las películas que tiene alquiladas el cliente
    private Pelicula[] peliculasAlquiladas;

    // Constructor: se ejecuta cuando creamos un nuevo cliente
    public Cliente(String DNI, String nombre, String codSocio,
                   String direccion, LocalDate fechaNacimiento) {

        // Comprobamos que el DNI no sea null y que tenga 8 números y una letra
        if (DNI == null || !DNI.matches("[0-9]{8}[A-Za-z]")) {
            throw new IllegalArgumentException("DNI no válido");
        }

        // Comprobamos que la fecha de nacimiento sea válida
        // y que el cliente tenga al menos 18 años
        if (fechaNacimiento == null ||
                Period.between(fechaNacimiento, LocalDate.now()).getYears() < 18) {
            throw new IllegalArgumentException("El cliente debe ser mayor de edad");
        }

        // Guardamos los datos recibidos en los atributos del objeto
        this.DNI = DNI;
        this.nombre = nombre;
        this.codSocio = codSocio;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;

        // Al crear el cliente todavía no tiene fecha de baja
        this.fechaBaja = null;

        // Creamos un array vacío porque al principio no tiene películas alquiladas
        this.peliculasAlquiladas = new Pelicula[0];
    }

    // GETTERS: permiten consultar los atributos privados de la clase

    public String getDNI() {
        return this.DNI;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getCodSocio() {
        return this.codSocio;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public LocalDate getFechaBaja() {
        return this.fechaBaja;
    }

    // Devolvemos una copia del array para evitar que desde fuera
    // puedan modificar directamente nuestro array original
    public Pelicula[] getPeliculasAlquiladas() {
        return Arrays.copyOf(this.peliculasAlquiladas,
                this.peliculasAlquiladas.length);
    }

    // MÉTODOS PARA MOSTRAR INFORMACIÓN

    // Devuelve la información completa del cliente
    public String mostrarInfoCliente() {
        return this.toString();
    }

    // Devuelve un texto con las películas que tiene alquiladas el cliente
    public String mostrarPeliculasAlquiladas() {

        // StringBuilder permite construir un texto añadiendo información
        StringBuilder sb = new StringBuilder();

        // Añadimos el nombre del cliente al principio del mensaje
        sb.append("Películas alquiladas por ")
                .append(this.nombre).append(":\n");

        // Comprobamos si el cliente tiene alguna película alquilada
        if (peliculasAlquiladas.length == 0) {

            sb.append("No tiene películas alquiladas.\n");

        } else {

            // Recorremos el array para mostrar todas las películas
            for (int i = 0; i < peliculasAlquiladas.length; i++) {

                // Añadimos la información de cada película
                sb.append(peliculasAlquiladas[i].mostrarInfoPelicula());
                sb.append("\n");
            }
        }

        // Devolvemos el texto completo
        return sb.toString();
    }

    // agregar pelicula a cliente

    public boolean agregarPeliculaAlquilada(Pelicula p) {

        // Comprobamos que la película exista y que el cliente no esté dado de baja
        if (p == null || this.fechaBaja != null) {
            return false;
        }

        // Recorremos el array para comprobar que la película no esté ya añadida
        for (int i = 0; i < peliculasAlquiladas.length; i++) {

            // Comparamos los códigos de las películas
            if (peliculasAlquiladas[i].getCod().equals(p.getCod())) {
                return false;
            }
        }

        // Ampliamos el array en una posición para poder guardar otra película
        peliculasAlquiladas = Arrays.copyOf(
                peliculasAlquiladas,
                peliculasAlquiladas.length + 1
        );

        // Guardamos la película en la última posición del array
        peliculasAlquiladas[peliculasAlquiladas.length - 1] = p;

        // Indicamos que la operación se ha realizado correctamente
        return true;
    }

    // eliminar pelicula de cliente

    public boolean eliminarPeliculaAlquilada(Pelicula p) {

        // Comprobamos que la película recibida no sea null
        if (p == null) {
            return false;
        }

        // Variable para guardar la posición de la película
        // Empieza en -1 porque todavía no sabemos dónde está
        int posicion = -1;

        // Recorremos el array buscando la película por su código
        for (int i = 0; i < peliculasAlquiladas.length; i++) {

            if (peliculasAlquiladas[i].getCod().equals(p.getCod())) {
                posicion = i;
                break; // Salimos del bucle cuando encontramos la película
            }
        }

        // Si la posición sigue siendo -1, significa que no hemos encontrado la película
        if (posicion == -1) {
            return false;
        }

        // Creamos un array nuevo con una posición menos
        Pelicula[] nuevoArray =
                new Pelicula[peliculasAlquiladas.length - 1];

        // Copiamos las películas al nuevo array, excepto la que queremos eliminar
        for (int i = 0, j = 0; i < peliculasAlquiladas.length; i++) {

            if (i != posicion) {
                nuevoArray[j] = peliculasAlquiladas[i];
                j++;
            }
        }

        // Sustituimos el array antiguo por el nuevo
        peliculasAlquiladas = nuevoArray;

        return true;
    }

    // baja cliente

    public boolean darBaja() {

        // No podemos dar de baja a un cliente que ya está dado de baja
        // ni a uno que todavía tiene películas alquiladas
        if (this.fechaBaja != null ||
                peliculasAlquiladas.length > 0) {
            return false;
        }

        // Guardamos la fecha actual como fecha de baja
        this.fechaBaja = LocalDate.now();

        return true;
    }

    //mostrar toda la informacion

    @Override
    public String toString() {

        // Creamos un StringBuilder para ir construyendo el texto
        final StringBuilder sb = new StringBuilder();

        // Añadimos los datos personales del cliente
        sb.append("DNI: ").append(DNI).append("\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Código socio: ").append(codSocio).append("\n");
        sb.append("Dirección: ").append(direccion).append("\n");
        sb.append("Fecha nacimiento: ").append(fechaNacimiento).append("\n");

        // Comprobamos si el cliente está dado de baja
        if (fechaBaja == null) {
            sb.append("Fecha baja: No está dado de baja\n");
        } else {
            sb.append("Fecha baja: ").append(fechaBaja).append("\n");
        }

        // Añadimos la lista de películas alquiladas
        sb.append("Películas alquiladas: ")
                .append(Arrays.toString(peliculasAlquiladas));

        // Devolvemos toda la información reunida
        return sb.toString();
    }
}
