import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Mascotas {

    protected String nombre;
    protected int edad;
    protected String estado;
    protected LocalDate fechaNacimiento;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Mascotas(String nombre, String estado, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.edad = LocalDate.now().getYear() - fechaNacimiento.getYear();
        this.estado = estado;
        this.fechaNacimiento = fechaNacimiento;
    }

    protected String muestra(){
        StringBuilder s = new StringBuilder();
        s.append("Nombre:").append(this.nombre);
        s.append("Edad:").append(this.edad);
        s.append("Estado:").append(this.estado);
        s.append("Fecha nacimiento:").append(this.fechaNacimiento.format(formatter)).append("\n");

        return s.toString();
    }

    public abstract String hablar();

    public String cumpleannos(){
        String cumpleannos = "La mascota" + this.nombre + "celebra su cumpleaños" + this.fechaNacimiento;
        this.estado = "Feliz";
        return cumpleannos;
    }

    public String morir(){
        String morir = "La mascota" + this.nombre + "ha fallecido hoy " + LocalDate.now();
        this.estado = "Fallecido";
        return morir;
    }
}
