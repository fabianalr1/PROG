import java.time.LocalDate;

public abstract class Aves extends Mascotas{

    protected String pico;
    protected boolean vuela;
    public Aves(String nombre, String estado, LocalDate fechaNacimiento,
                String pico, boolean vuela) {
        super(nombre, estado, fechaNacimiento);
        this.pico = pico;
        this.vuela = vuela;
    }

    public abstract String volar();

    public String getPico() {
        return this.pico;
    }

    public boolean isVuela() {
        return this.vuela;
    }
}
