package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.Arrays;

public class VideoDaw {

    // ATRIBUTOS: guardan la información del videoclub
    // CIF identificador del videoclub.
    // Es final porque no queremos que cambie después de crear el objeto.
    private final String CIF;

    // Dirección del videoclub
    private String direccion;

    // Fecha en la que se dio de alta el videoclub
    private LocalDate fechaAlta;

    // Arrays donde guardamos todas las películas y clientes registrados
    private Pelicula[] peliculasRegistradas;
    private Cliente[] clientesRegistrados;

    // CONSTRUCTOR: se ejecuta cuando creamos un nuevo videoclub
    public VideoDaw(String CIF, String direccion, LocalDate fechaAlta) {

        // Guardamos los datos recibidos en sus atributos
        this.CIF = CIF;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;

        // Creamos dos arrays vacíos porque todavía no hay
        // películas ni clientes registrados
        this.peliculasRegistradas = new Pelicula[0];
        this.clientesRegistrados = new Cliente[0];
    }

    // GETTERS: permiten consultar los atributos privados

    public String getCIF() {
        return this.CIF;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    // Devolvemos una copia del array para evitar que desde fuera
    // puedan modificar directamente el array original
    public Pelicula[] getPeliculasRegistradas() {
        return Arrays.copyOf(
                this.peliculasRegistradas,
                this.peliculasRegistradas.length
        );
    }

    // Devolvemos una copia del array de clientes
    public Cliente[] getClientesRegistrados() {
        return Arrays.copyOf(
                this.clientesRegistrados,
                this.clientesRegistrados.length
        );
    }

    // metodo para mostrar info de video club
    public String mostrarInfoVideoClub() {

        // Utilizamos toString para obtener los datos del videoclub
        return this.toString();
    }

    // metodo para ver clientes registrados

    public String mostrarClientesRegistrados() {

        // Creamos un StringBuilder para construir el texto
        StringBuilder sb = new StringBuilder();

        // Añadimos un título
        sb.append("CLIENTES REGISTRADOS\n");

        // Comprobamos si hay clientes registrados
        if (clientesRegistrados.length == 0) {

            sb.append("No hay clientes registrados.\n");

        } else {

            // Recorremos el array para mostrar todos los clientes
            // c representa cada cliente del array
            for (Cliente c : clientesRegistrados) {

                // Añadimos la información de cada cliente
                sb.append(c.mostrarInfoCliente());
                sb.append("\n");
            }
        }

        // Devolvemos el texto completo
        return sb.toString();
    }

    // mostrar peliculas registradas

    public String mostrarPeliculasRegistradas() {

        // Creamos un StringBuilder para construir el texto
        StringBuilder sb = new StringBuilder();

        // Añadimos un título
        sb.append("PELÍCULAS REGISTRADAS\n");

        // Comprobamos si hay películas registradas
        if (peliculasRegistradas.length == 0) {

            sb.append("No hay películas registradas.\n");

        } else {

            // Recorremos el array para mostrar todas las películas
            // p representa cada película del array
            for (Pelicula p : peliculasRegistradas) {

                // Añadimos la información de cada película
                sb.append(p.mostrarInfoPelicula());
                sb.append("\n");
            }
        }

        // Devolvemos el texto completo
        return sb.toString();
    }

    // registrar cliente

    public boolean registrarCliente(Cliente c) {

        // Comprobamos que el cliente no sea null
        // y que no esté dado de baja
        if (c == null || c.getFechaBaja() != null) {
            return false;
        }

        // Recorremos los clientes registrados para comprobar
        // que no exista otro cliente con el mismo DNI
        for (Cliente cliente : clientesRegistrados) {

            // Comparamos los DNI sin distinguir entre mayúsculas y minúsculas
            if (cliente.getDNI().equalsIgnoreCase(c.getDNI())) {
                return false;
            }
        }

        // Ampliamos el array en una posición para guardar el nuevo cliente
        clientesRegistrados = Arrays.copyOf(
                clientesRegistrados,
                clientesRegistrados.length + 1
        );

        // Guardamos el cliente en la última posición del array
        clientesRegistrados[clientesRegistrados.length - 1] = c;

        return true;
    }

    // registrar pelicula

    public boolean registrarPelicula(Pelicula p) {

        // Comprobamos que la película no sea null
        // y que no esté dada de baja
        if (p == null || p.getFechaBaja() != null) {
            return false;
        }

        // Recorremos las películas para comprobar
        // que no exista otra con el mismo código
        for (Pelicula pelicula : peliculasRegistradas) {

            // Comparamos los códigos de las películas
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return false;
            }
        }

        // Ampliamos el array en una posición
        peliculasRegistradas = Arrays.copyOf(
                peliculasRegistradas,
                peliculasRegistradas.length + 1
        );

        // Guardamos la película en la última posición
        peliculasRegistradas[peliculasRegistradas.length - 1] = p;

        return true;
    }

    // comprobar si cliente esta resgistrado

    private boolean clienteRegistrado(Cliente c) {

        // Si el cliente es null, no puede estar registrado
        if (c == null) {
            return false;
        }

        // Recorremos el array de clientes
        for (Cliente cliente : clientesRegistrados) {

            // Comprobamos si existe un cliente con el mismo DNI
            if (cliente.getDNI().equalsIgnoreCase(c.getDNI())) {
                return true;
            }
        }

        // Si termina el bucle sin encontrarlo, no está registrado
        return false;
    }

    // comprobrar si pelicula esta registrada

    private boolean peliculaRegistrada(Pelicula p) {

        // Si la película es null, no está registrada
        if (p == null) {
            return false;
        }

        // Recorremos el array de películas
        for (Pelicula pelicula : peliculasRegistradas) {

            // Comprobamos si existe una película con el mismo código
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return true;
            }
        }

        // Si no encontramos el código, la película no está registrada
        return false;
    }

    // metodo para ver si una pelicula esta alquilada por un cliente

    private boolean clienteTienePelicula(Cliente c, Pelicula p) {

        // Obtenemos las películas que tiene alquiladas el cliente
        // y recorremos ese array
        for (Pelicula pelicula : c.getPeliculasAlquiladas()) {

            // Comprobamos si alguna tiene el mismo código
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return true;
            }
        }

        // Si no encontramos la película, el cliente no la tiene
        return false;
    }

    // alquilar pelicula

    public boolean alquilarPelicula(Pelicula p, Cliente c) {

        // Comprobamos que tanto la película como el cliente
        // estén registrados en el videoclub
        if (!peliculaRegistrada(p) || !clienteRegistrado(c)) {
            return false;
        }

        // Comprobamos que ninguno esté dado de baja
        // y que la película no esté ya alquilada
        if (p.getFechaBaja() != null ||
                c.getFechaBaja() != null ||
                p.isAlquilada()) {
            return false;
        }

        // Añadimos la película al array de películas del cliente
        // Si no se puede añadir, cancelamos el alquiler
        if (!c.agregarPeliculaAlquilada(p)) {
            return false;
        }

        // Intentamos cambiar el estado de la película a alquilada
        if (!p.alquilar()) {

            // Si no se consigue alquilar, eliminamos la película
            // del array del cliente para deshacer la operación
            c.eliminarPeliculaAlquilada(p);

            return false;
        }

        // Si todas las comprobaciones han salido bien, el alquiler se realiza
        return true;
    }

    // devolver pelicula

    public boolean devolverPelicula(Pelicula p, Cliente c) {

        // Comprobamos que la película y el cliente estén registrados
        if (!peliculaRegistrada(p) || !clienteRegistrado(c)) {
            return false;
        }

        // Comprobamos que la película esté alquilada
        // y que pertenezca a ese cliente
        if (!p.isAlquilada() ||
                !clienteTienePelicula(c, p)) {
            return false;
        }

        // Guardamos la fecha del alquiler antes de devolver la película
        // porque el metodo devolvera null
        LocalDateTime fechaAlquiler = p.getFechaAlquiler();

        // Comprobamos que exista una fecha de alquiler
        if (fechaAlquiler == null) {
            return false;
        }

        // Calculamos las horas transcurridas desde el alquiler
        // hasta el momento actual
        long horas = Duration.between(
                fechaAlquiler,
                LocalDateTime.now()
        ).toHours();

        // Intentamos cambiar el estado de la película a disponible
        if (!p.devolver()) {
            return false;
        }

        // Eliminamos la película del array del cliente
        if (!c.eliminarPeliculaAlquilada(p)) {
            return false;
        }

        // Comprobamos si se han superado las 48 horas permitidas
        if (horas > 48) {

            // Mostramos un aviso si se ha superado ese tiempo
            System.out.println(
                    "ADVERTENCIA: Se han superado las 48 horas de alquiler."
            );
        }

        return true;
    }

    // baja cliente

    public boolean darBajaCliente(Cliente c) {

        // Comprobamos que el cliente esté registrado
        if (!clienteRegistrado(c)) {
            return false;
        }

        // Llamamos al metodo dar de baja a cliente
        // que comprobará si puede darse de baja
        return c.darBaja();
    }

    // baja pelicula

    public boolean darBajaPelicula(Pelicula p) {

        // Comprobamos que la película esté registrada
        if (!peliculaRegistrada(p)) {
            return false;
        }

        // metodo para dar de baja a pelicula
        // que comprobará si puede darse de baja
        return p.darBaja();
    }

        /*metodo toString: convierte los datos del videoclub en un texto
         */

    @Override
    public String toString() {

        // Creamos un StringBuilder para construir el texto
        StringBuilder sb = new StringBuilder();

        // Añadimos los datos del videoclub
        sb.append("CIF: ").append(CIF).append("\n");
        sb.append("Dirección: ").append(direccion).append("\n");
        sb.append("Fecha alta: ").append(fechaAlta).append("\n");

        // Devolvemos toda la información reunida
        return sb.toString();
    }
}
