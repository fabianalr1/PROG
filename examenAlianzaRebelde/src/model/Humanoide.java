package model;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public abstract class Humanoide {

    private String nombre;
    private LocalDate fechaNacimiento;
    private final String DIE;
    private String planetaOrigen;
    private String numIdentificador;

    public Humanoide(String nombre, LocalDate fechaNacimiento,
                     String DIE, String planetaOrigen, String numIdentificador) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.DIE = DIE;
        this.planetaOrigen = planetaOrigen;
        this.numIdentificador = numIdentificador;
    }

    public String calcularEdad(){

        if (DIE == null || !DIE.matches("[0-8]{8} [A-Za-z]")){
            throw new IllegalArgumentException("DIE no válido");
        }
        if (fechaNacimiento == null || Period.between(fechaNacimiento, LocalDate.now()).getYears() <18){
            throw new IllegalArgumentException("Debe ser mayor de edad");
        }
        return "";
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Humanoide{");
        sb.append("Nombre:").append(this.nombre).append("\n");
        sb.append("Fecha Nacimiento:").append(this.fechaNacimiento).append("\n");
        sb.append("DIE:").append(this.DIE).append("\n");
        sb.append("Planeta Origen:").append(planetaOrigen).append("\n");
        sb.append("Num Identificador:").append(this.numIdentificador).append("\n");

        return sb.toString();
    }
}
