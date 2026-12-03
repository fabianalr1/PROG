import java.time.LocalDate;

public class Loro extends Aves{
    private String origen;
    private boolean habla;


    public Loro(String nombre, String estado, LocalDate fechaNacimiento, String pico, boolean vuela,
                String origen, boolean habla) {
        super(nombre, estado, fechaNacimiento, pico, vuela);
        this.origen = origen;
        this.habla = habla;
    }

    public String getOrigen() {
        return this.origen;
    }

    public boolean isHabla() {
        return this.habla;
    }

    public void setHabla(boolean habla) {
        this.habla = habla;
    }

    @Override
    public String volar() {
        return this.vuela ? "SI" : "NO";
    }

    @Override
    public String hablar() {
        return this.habla ? "Hola!!! " : "Grrrr";
    }

    public String saludar(){
        return this.habla ? "Hola, tu cara es rara!!!!" : "Grrrr";
    }

    @Override
    protected String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Pico").append(this.pico).append("\n");
        sb.append("Vuelva").append(this.vuela ? "SI" : "NO").append("\n");
        sb.append("Origen: ").append(this.origen).append("\n");
        String puedeHablar = this.habla ? "SI" : "NO"; //Operador ternario

        sb.append("Habla: ").append(puedeHablar).append("\n");

        return sb.toString();
    }
}