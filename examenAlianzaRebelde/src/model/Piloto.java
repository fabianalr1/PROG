package model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Piloto extends Humanoide {
    private TipoNave tipoNave;
    private Rango rango;
    private final int idPiloto;
    private String indicativo;
    private LocalDate fechaAlta;
    private int horasVuelo;
    private double punteria;
    private double maniobra;
    private int contadorPilotos =  0;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Piloto(String nombre, LocalDate fechaNacimiento, String DIE, String planetaOrigen,
                  String numIdentificador, TipoNave tipoNave, Rango rango, int idPiloto, String indicativo,
                  LocalDate fechaAlta, int horasVuelo, double punteria, double maniobra) {
        super(nombre, fechaNacimiento, DIE, planetaOrigen, numIdentificador);
        this.tipoNave = tipoNave;
        this.rango = rango;
        this.idPiloto = idPiloto;
        this.indicativo = String.format("[A-Z]{3-10}", contadorPilotos++);
        this.fechaAlta = LocalDate.now();
        this.horasVuelo = horasVuelo;
        this.punteria = punteria;
        this.maniobra = maniobra;

    }
    public TipoNave getTipoNave() {
        return this.tipoNave;
    }

    public Rango getRango() {
        return this.rango;
    }

    public int getIdPiloto() {
        return this.idPiloto;
    }

    public String getIndicativo() {
        return this.indicativo;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public int getHorasVuelo() {
        return this.horasVuelo;
    }

    public double getPunteria() {
        return this.punteria;
    }

    public double getManiobra() {
        return maniobra;
    }

    public double calcularEficiencia(){
        String calcularEficiencia = "Las horas del vuelo son" + Math.min(100.0,10) + this.horasVuelo;
        return calcularEficiencia();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Tipo Nave:").append(this.tipoNave).append("\n");
        sb.append("Rango:").append(this.rango).append("\n");
        sb.append("Id Piloto:").append(this.idPiloto).append("\n");
        sb.append("Indicativo:").append(this.indicativo).append("\n");
        sb.append("Fecha Alta:").append(this.fechaAlta).append("\n");
        sb.append("Horas Vuelo:").append(this.horasVuelo).append("\n");
        sb.append("Punteria:").append(this.punteria).append("\n");
        sb.append("Maniobra:").append(this.maniobra).append("\n");

        return sb.toString();
    }
}
