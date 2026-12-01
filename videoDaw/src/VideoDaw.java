import model.Cliente;
import model.Pelicula;
import model.Genero;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.Arrays;

public class VideoDaw {

    private final String CIF;
    private String direccion;
    private LocalDate fechaAlta;
    private Pelicula[] peliculasRegistradas;
    private Cliente[] clientesRegistrados;

    public VideoDaw(String CIF, String direccion, LocalDate fechaAlta) {

        this.CIF = CIF;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;
        this.peliculasRegistradas = new Pelicula[0];
        this.clientesRegistrados = new Cliente[0];
    }

    // GETTERS

    public String getCIF() {
        return this.CIF;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public Pelicula[] getPeliculasRegistradas() {
        return Arrays.copyOf(
                this.peliculasRegistradas,
                this.peliculasRegistradas.length
        );
    }

    public Cliente[] getClientesRegistrados() {
        return Arrays.copyOf(
                this.clientesRegistrados,
                this.clientesRegistrados.length
        );
    }

    // metodo para mostrar info de videoclub
    public String mostrarInfoPelicula() {
        return this.toString();
    }

    // metodo para ver clientes registrados

    public String mostrarClientesRegistrados() {
        StringBuilder sb = new StringBuilder();
        sb.append("CLIENTES REGISTRADOS\n");

        if (clientesRegistrados.length == 0) {
            sb.append("No hay clientes registrados.\n");
        } else {
            for (Cliente c : clientesRegistrados) {
                sb.append(c.mostrarInfoCliente());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    // mostrar peliculas registradas

    public String mostrarPeliculasRegistradas() {

        StringBuilder sb = new StringBuilder();
        sb.append("PELÍCULAS REGISTRADAS\n");

        if (peliculasRegistradas.length == 0) {
            sb.append("No hay películas registradas.\n");
        } else {
            for (Pelicula p : peliculasRegistradas) {
                sb.append(p.mostrarInfoPelicula());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    // registrar cliente

    public boolean registrarCliente(Cliente c) {

        if (c == null || c.getFechaBaja() != null) {
            return false;
        }
        for (Cliente cliente : clientesRegistrados) {
            if (cliente.getDNI().equalsIgnoreCase(c.getDNI())) {
                return false;
            }
        }
        clientesRegistrados = Arrays.copyOf(
                clientesRegistrados,
                clientesRegistrados.length + 1
        );
        clientesRegistrados[clientesRegistrados.length - 1] = c;

        return true;
    }

    // registrar pelicula

    public boolean registrarPelicula(Pelicula p) {

        if (p == null || p.getFechaBaja() != null) {
            return false;
        }
        for (Pelicula pelicula : peliculasRegistradas) {
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return false;
            }
        }
        peliculasRegistradas = Arrays.copyOf(
                peliculasRegistradas,
                peliculasRegistradas.length + 1
        );
        peliculasRegistradas[peliculasRegistradas.length - 1] = p;

        return true;
    }

    // comprobar si cliente esta resgistrado

    private boolean clienteRegistrado(Cliente c) {
        if (c == null) {
            return false;
        }
        for (Cliente cliente : clientesRegistrados) {
            if (cliente.getDNI().equalsIgnoreCase(c.getDNI())) {
                return true;
            }
        }
        return false;
    }

    // comprobrar si pelicula esta registrada
    private boolean peliculaRegistrada(Pelicula p) {

        if (p == null) {
            return false;
        }
        for (Pelicula pelicula : peliculasRegistradas) {
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return true;
            }
        }
        return false;
    }

    // metodo para ver si una pelicula está alquilada por un cliente
    private boolean clienteTienePelicula(Cliente c, Pelicula p) {

        for (Pelicula pelicula : c.getPeliculasAlquiladas()) {
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return true;
            }
        }
        return false;
    }

    // alquilar pelicula
    public boolean alquilarPelicula(Pelicula p, Cliente c) {

        if (!peliculaRegistrada(p) || !clienteRegistrado(c)) {
            return false;
        }
        if (p.getFechaBaja() != null ||
                c.getFechaBaja() != null ||
                p.isAlquilada()) {
            return false;
        }
        if (!c.agregarPeliculaAlquilada(p)) {
            return false;
        }
        if (!p.alquilar()) {
            c.eliminarPeliculaAlquilada(p);
            return false;
        }
        return true;
    }

    // devolver pelicula
    public boolean devolverPelicula(Pelicula p, Cliente c) {
        if (!peliculaRegistrada(p) || !clienteRegistrado(c)) {
            return false;
        }
        if (!p.isAlquilada() ||
                !clienteTienePelicula(c, p)) {
            return false;
        }
        LocalDateTime fechaAlquiler = p.getFechaAlquiler();

        if (fechaAlquiler == null) {
            return false;
        }
        long horas = Duration.between(
                fechaAlquiler,
                LocalDateTime.now()
        ).toHours();
        if (!p.devolver()) {
            return false;
        }
        if (!c.eliminarPeliculaAlquilada(p)) {
            return false;
        }
        if (horas > 48) {
            IO.println("ADVERTENCIA: Se han superado las 48 horas de alquiler.");
        }
        return true;
    }

    // baja cliente
    public boolean darBajaCliente(Cliente c) {

        if (!clienteRegistrado(c)) {
            return false;
        }
        return c.darBaja();
    }

    // baja pelicula
    public boolean darBajaPelicula(Pelicula p) {

        if (!peliculaRegistrada(p)) {
            return false;
        }
        return p.darBaja();
    }

    //metodo toString: convierte los datos del videoclub en un texto
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("CIF: ").append(CIF).append("\n");
        sb.append("Dirección: ").append(direccion).append("\n");
        sb.append("Fecha alta: ").append(fechaAlta).append("\n");

        return sb.toString();
    }
}
