import model.Cliente;
import model.Genero;
import model.MiUtils;
import model.Pelicula;
import java.time.LocalDate;

public class Main {

    private static VideoDaw videoDaw;

    public static void main(String[] args) {

        String opcion;

        String[] opciones = {
                "1. Crear y registrar VideoClub en la franquicia",
                "2. Registrar película en videoclub",
                "3. Crear y registrar cliente en videoclub",
                "4. Alquilar película",
                "5. Devolver película",
                "6. Dar de baja cliente",
                "7. Dar de baja película",
                "8. Salir"
        };

        do {
            opcion = MiUtils.generarMenuOpciones(opciones);

            switch (opcion) {

                case "1" -> crearVideoDaw();

                case "2" -> registrarPelicula();

                case "3" -> registrarCliente();

                case "4" -> alquilarPelicula();

                case "5" -> devolverPelicula();

                case "6" -> darBajaCliente();

                case "7" -> darBajaPelicula();

                case "8" -> IO.println("Fin del programa.");

                default -> IO.println("Seleccione una opción correcta.");
            }

        } while (!opcion.equals("8"));
    }

    // Crea el videoclub.
    private static void crearVideoDaw() {

        if (videoDaw != null) {
            System.out.println("El videoclub ya está creado.");
            return;
        }

        String cif = MiUtils.leerTextoPantalla("Introduzca el CIF:");
        String direccion = MiUtils.leerTextoPantalla("Introduzca la dirección:");

        videoDaw = new VideoDaw(cif, direccion, LocalDate.now());

        IO.println("Videoclub creado correctamente.");
    }

    // Registra una película.
    private static void registrarPelicula() {

        if (videoDaw == null) {
            IO.println("Primero debe crear el videoclub.");
            return;
        }

        String cod = MiUtils.leerTextoPantalla("Código de película:");
        String titulo = MiUtils.leerTextoPantalla("Título:");

        IO.println("Géneros disponibles:");
        for (Genero genero : Genero.values()) {
            IO.println(genero);
        }

        Genero genero;

        try {
            genero = Genero.valueOf(
                    MiUtils.leerTextoPantalla("Introduzca el género:").toUpperCase());
        } catch (IllegalArgumentException e) {
            IO.println("Género incorrecto.");
            return;
        }

        Pelicula p = new Pelicula(cod, titulo, genero, LocalDate.now());

        if (videoDaw.registrarPelicula(p)) {
            IO.println("Película registrada correctamente.");
        } else {
            IO.println("No se ha podido registrar la película.");
        }
    }

    // Crea y registra un cliente.
    private static void registrarCliente() {

        if (videoDaw == null) {
            IO.println("Primero debe crear el videoclub.");
            return;
        }

        try {
            String dni = MiUtils.comprobarPatronRepetidamente(
                    "DNI:", "[0-9]{8}[A-Za-z]");

            String nombre = MiUtils.leerTextoPantalla("Nombre:");
            String codSocio = MiUtils.leerTextoPantalla("Código de socio:");
            String direccion = MiUtils.leerTextoPantalla("Dirección:");

            LocalDate fechaNacimiento = LocalDate.parse(
                    MiUtils.leerTextoPantalla("Fecha de nacimiento (AAAA-MM-DD):"));

            Cliente c = new Cliente(dni, nombre, codSocio,
                    direccion, fechaNacimiento);

            if (videoDaw.registrarCliente(c)) {
                IO.println("Cliente registrado correctamente.");
            } else {
                IO.println("El cliente ya existe o no puede registrarse.");
            }

        } catch (IllegalArgumentException e) {
            IO.println("Error: " + e.getMessage());
        }
    }

    // Busca una película por su código.
    private static Pelicula buscarPelicula() {

        String cod = MiUtils.leerTextoPantalla("Código de película:");

        for (Pelicula p : videoDaw.getPeliculasRegistradas()) {
            if (p.getCod().equalsIgnoreCase(cod)) {
                return p;
            }
        }

        return null;
    }

    // Busca un cliente por su DNI.
    private static Cliente buscarCliente() {

        String dni = MiUtils.leerTextoPantalla("DNI del cliente:");

        for (Cliente c : videoDaw.getClientesRegistrados()) {
            if (c.getDNI().equalsIgnoreCase(dni)) {
                return c;
            }
        }

        return null;
    }

    // Alquila una película.
    private static void alquilarPelicula() {

        if (videoDaw == null) {
            IO.println("Primero debe crear el videoclub.");
            return;
        }

        Pelicula p = buscarPelicula();
        Cliente c = buscarCliente();

        if (videoDaw.alquilarPelicula(p, c)) {
            IO.println("Alquiler realizado correctamente.");
        } else {
            IO.println("No se ha podido realizar el alquiler.");
        }
    }

    // Devuelve una película.
    private static void devolverPelicula() {

        if (videoDaw == null) {
            IO.println("Primero debe crear el videoclub.");
            return;
        }

        Pelicula p = buscarPelicula();
        Cliente c = buscarCliente();

        if (videoDaw.devolverPelicula(p, c)) {
            IO.println("Devolución realizada correctamente.");
        } else {
            IO.println("No se ha podido realizar la devolución.");
        }
    }

    // Da de baja a un cliente.
    private static void darBajaCliente() {

        if (videoDaw == null) {
            IO.println("Primero debe crear el videoclub.");
            return;
        }

        Cliente c = buscarCliente();

        if (videoDaw.darBajaCliente(c)) {
            IO.println("Cliente dado de baja correctamente.");
        } else {
            IO.println("No se ha podido dar de baja al cliente.");
        }
    }

    // Da de baja una película.
    private static void darBajaPelicula() {

        if (videoDaw == null) {
            IO.println("Primero debe crear el videoclub.");
            return;
        }

        Pelicula p = buscarPelicula();

        if (videoDaw.darBajaPelicula(p)) {
            IO.println("Película dada de baja correctamente.");
        } else {
            IO.println("No se ha podido dar de baja la película.");
        }
    }
}