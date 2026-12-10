
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Pokemon {

    // Formato para fechas que solo tienen dia, mes y año
    private final DateTimeFormatter dtfFecha =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Formato para fechas que tienen dia y hora
    private final DateTimeFormatter dtfFechaHora =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    // Contador para generar codigos automaticamente
    private static int contador = 0;

    // Atributos comunes de todos los Pokemon
    private String codigo;
    private String nombre;
    private int nivel;
    private GeneroPokemon genero;

    private LocalDate fechaRegistro;
    private LocalDate fechaBaja;
    private LocalDateTime fechaCaptura;

    private boolean capturado;

    // Constructor
    public Pokemon(String nombre, int nivel, GeneroPokemon genero) {

        this.codigo = String.format("P-%04d", ++contador);

        this.nombre = nombre;
        this.nivel = nivel;
        this.genero = genero;

        // Guardamos la fecha actual de registro
        this.fechaRegistro = LocalDate.now();

        // Al principio no esta dado de baja ni capturado
        this.fechaBaja = null;
        this.fechaCaptura = null;
        this.capturado = false;
    }

    // GETTERS

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public GeneroPokemon getGenero() {
        return genero;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public LocalDateTime getFechaCaptura() {
        return fechaCaptura;
    }

    public boolean isCapturado() {
        return capturado;
    }

    // SETTERS

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setFechaCaptura(LocalDateTime fechaCaptura) {
        this.fechaCaptura = fechaCaptura;
    }

    public void setCapturado(boolean capturado) {
        this.capturado = capturado;
    }

    // Metodo abstracto: cada Pokemon hijo lo realiza a su manera
    public abstract void atacar();

    // Mostrar informacion del Pokemon
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("Codigo: ").append(codigo).append("\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Nivel: ").append(nivel).append("\n");
        sb.append("Tipo: ").append(genero).append("\n");

        sb.append("Fecha de registro: ")
                .append(fechaRegistro.format(dtfFecha)).append("\n");

        sb.append("Fecha de captura: ");

        if (fechaCaptura != null) {
            sb.append(fechaCaptura.format(dtfFechaHora));
        } else {
            sb.append("No capturado");
        }

        sb.append("\nFecha de baja: ");

        if (fechaBaja != null) {
            sb.append(fechaBaja.format(dtfFecha));
        } else {
            sb.append("No tiene");
        }

        sb.append("\nCapturado: ").append(capturado);

        return sb.toString();
    }
}