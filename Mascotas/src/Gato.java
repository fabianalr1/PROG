import java.time.LocalDate;

public class Gato extends Mascotas{
    private String color;
    private boolean peloLargo;

    public Gato(String nombre, String estado, LocalDate fechaNacimiento, String color,
                boolean peloLargo) {
        super(nombre, estado, fechaNacimiento);
        this.color = color;
        this.peloLargo = peloLargo;
    }

    public String getColor() {
        return this.color;
    }

    public boolean isPeloLargo() {
        return this.peloLargo;
    }

    public void setPeloLargo(boolean peloLargo) {
        this.peloLargo = peloLargo;
    }

    @Override
    public String hablar() {
        return "miau miau";
    }

    @Override
    protected String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Color: ").append(this.color).append("\n");
        String s = this.peloLargo ? "SI" : "NO"; //Operador ternario
        sb.append("Pelo Largo: ").append(s).append("\n");
        return sb.toString();
    }
}