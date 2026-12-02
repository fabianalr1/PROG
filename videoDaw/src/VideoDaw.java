import model.Cliente;
import model.Pelicula;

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

    // Constructor.
    public VideoDaw(String CIF, String direccion, LocalDate fechaAlta) {
        this.CIF = CIF;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;
        this.peliculasRegistradas = new Pelicula[0];
        this.clientesRegistrados = new Cliente[0];
    }

    // Getters.
    public String getCIF() {
        return CIF;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public Pelicula[] getPeliculasRegistradas() {
        return Arrays.copyOf(peliculasRegistradas,
                peliculasRegistradas.length);
    }

    public Cliente[] getClientesRegistrados() {
        return Arrays.copyOf(clientesRegistrados,
                clientesRegistrados.length);
    }

    // Muestra la información general del videoclub.
    public String mostrarInfoVideoClub() {
        return this.toString();
    }

    // Muestra todas las películas registradas.
    public String mostrarPeliculasRegistradas() {

        StringBuilder sb = new StringBuilder();

        if (peliculasRegistradas.length == 0) {
            sb.append("No hay películas registradas.");
        } else {
            for (Pelicula p : peliculasRegistradas) {
                sb.append(p.mostrarInfoPelicula()).append("\n\n");
            }
        }

        return sb.toString();
    }

    // Muestra todos los clientes registrados.
    public String mostrarClientesRegistrados() {

        StringBuilder sb = new StringBuilder();

        if (clientesRegistrados.length == 0) {
            sb.append("No hay clientes registrados.");
        } else {
            for (Cliente c : clientesRegistrados) {
                sb.append(c.mostrarInfoCliente()).append("\n\n");
            }
        }

        return sb.toString();
    }

    // Registra un cliente si no existe previamente.
    public boolean registrarCliente(Cliente c) {

        if (c == null || c.getFechaBaja() != null ||
                clienteRegistrado(c)) {
            return false;
        }

        clientesRegistrados = Arrays.copyOf(clientesRegistrados,
                clientesRegistrados.length + 1);

        clientesRegistrados[clientesRegistrados.length - 1] = c;

        return true;
    }

    // Registra una película si no existe previamente.
    public boolean registrarPelicula(Pelicula p) {

        if (p == null || p.getFechaBaja() != null ||
                peliculaRegistrada(p)) {
            return false;
        }

        peliculasRegistradas = Arrays.copyOf(peliculasRegistradas,
                peliculasRegistradas.length + 1);

        peliculasRegistradas[peliculasRegistradas.length - 1] = p;

        return true;
    }

    // Comprueba si el cliente ya está registrado.
    private boolean clienteRegistrado(Cliente c) {

        for (Cliente cliente : clientesRegistrados) {
            if (cliente.getDNI().equalsIgnoreCase(c.getDNI())) {
                return true;
            }
        }

        return false;
    }

    // Comprueba si la película ya está registrada.
    private boolean peliculaRegistrada(Pelicula p) {

        for (Pelicula pelicula : peliculasRegistradas) {
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return true;
            }
        }

        return false;
    }

    // Comprueba si un cliente tiene alquilada una película.
    private boolean clienteTienePelicula(Cliente c, Pelicula p) {

        for (Pelicula pelicula : c.getPeliculasAlquiladas()) {
            if (pelicula.getCod().equalsIgnoreCase(p.getCod())) {
                return true;
            }
        }

        return false;
    }

    // Alquila una película a un cliente.
    public boolean alquilarPelicula(Pelicula p, Cliente c) {

        if (p == null || c == null) {
            return false;
        }

        if (!peliculaRegistrada(p) || !clienteRegistrado(c)) {
            return false;
        }

        if (p.getFechaBaja() != null || c.getFechaBaja() != null
                || p.isAlquilada()) {
            return false;
        }

        if (clienteTienePelicula(c, p)) {
            return false;
        }

        // Añadimos la película al array del cliente.
        Pelicula[] nuevasPeliculas = Arrays.copyOf(
                c.getPeliculasAlquiladas(),
                c.getPeliculasAlquiladas().length + 1);

        nuevasPeliculas[nuevasPeliculas.length - 1] = p;
        c.setPeliculasAlquiladas(nuevasPeliculas);

        // Actualizamos el estado de la película.
        p.setAlquilada(true);
        p.setFechaAlquiler(LocalDateTime.now());

        IO.println("¿Está alquilada?: " + p.isAlquilada());
        IO.println("Fecha de alquiler: " + p.getFechaAlquiler());

        IO.println("Películas alquiladas por el cliente:");
        IO.println(c.mostrarPeliculasAlquiladas());
        return true;
    }

    // Devuelve una película y comprueba el límite de 48 horas.
    public boolean devolverPelicula(Pelicula p, Cliente c) {

        if (p == null || c == null) {
            return false;
        }

        if (!peliculaRegistrada(p) || !clienteRegistrado(c)) {
            return false;
        }

        if (!p.isAlquilada() || !clienteTienePelicula(c, p)) {
            return false;
        }

        LocalDateTime fechaAlquiler = p.getFechaAlquiler();

        if (fechaAlquiler == null) {
            return false;
        }

        // Calculamos las horas transcurridas desde el alquiler.
        long horas = Duration.between(
                fechaAlquiler, LocalDateTime.now()).toHours();
        horas = 49;

        // Eliminamos la película del array del cliente.
        Pelicula[] peliculasCliente = c.getPeliculasAlquiladas();

        Pelicula[] nuevasPeliculas = new Pelicula[
                peliculasCliente.length - 1];

        int j = 0;

        for (int i = 0; i < peliculasCliente.length; i++) {
            if (!peliculasCliente[i].getCod().equalsIgnoreCase(p.getCod())) {
                nuevasPeliculas[j] = peliculasCliente[i];
                j++;
            }
        }

        c.setPeliculasAlquiladas(nuevasPeliculas);

        // Actualizamos el estado de la película.
        p.setAlquilada(false);
        p.setFechaAlquiler(null);

        if (horas > 48) {
            IO.println("ADVERTENCIA: Se ha superado el plazo de 48 horas.");
        }
        IO.println("¿Está alquilada?: " + p.isAlquilada());
        IO.println("Fecha de alquiler: " + p.getFechaAlquiler());
        IO.println(c.mostrarPeliculasAlquiladas());

        return true;
    }

    // Da de baja un cliente si no tiene películas alquiladas.
    public boolean darBajaCliente(Cliente c) {

        if (c == null || !clienteRegistrado(c)
                || c.getFechaBaja() != null
                || c.getPeliculasAlquiladas().length > 0) {
            return false;
        }

        c.setFechaBaja(LocalDate.now());

        return true;
    }

    // Da de baja una película si no está alquilada.
    public boolean darBajaPelicula(Pelicula p) {

        if (p == null || !peliculaRegistrada(p)
                || p.isAlquilada() || p.getFechaBaja() != null) {
            return false;
        }

        p.setFechaBaja(LocalDate.now());

        return true;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("CIF: ").append(CIF);
        sb.append("\nDirección: ").append(direccion);
        sb.append("\nFecha de alta: ").append(fechaAlta);
        sb.append("\nNúmero de películas: ")
                .append(peliculasRegistradas.length);
        sb.append("\nNúmero de clientes: ")
                .append(clientesRegistrados.length);

        return sb.toString();
    }
}