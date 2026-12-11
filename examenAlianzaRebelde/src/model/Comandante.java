package model;

import java.time.LocalDate;

public class Comandante extends Piloto {
    private final String codComandante;
    private double estrategia;
    private double liderazgo;
    private int contadorComandantes = 0;

    public Comandante(String nombre, LocalDate fechaNacimiento, String DIE, String planetaOrigen,
                      String numIdentificador, TipoNave tipoNave, Rango rango, int idPiloto, String indicativo,
                      LocalDate fechaAlta, int horasVuelo, double punteria, double maniobra,String codComandante,
                      double estrategia, double liderazgo) {
        super(nombre, fechaNacimiento, DIE, planetaOrigen, numIdentificador, tipoNave, Rango.ALMIRANTE,
                idPiloto, indicativo, fechaAlta, horasVuelo, punteria, maniobra);

        this.codComandante = String.format("CMD-%04d",contadorComandantes ++);
        this.estrategia = estrategia;
        this.liderazgo = liderazgo;
    }

    public String getCodComandante() {
        return this.codComandante;
    }

    public double getEstrategia() {
        return this.estrategia;
    }

    public double getLiderazgo() {
        return this.liderazgo;
    }

    @Override
    public double calcularEficiencia() {
        String calcularEficiencia = "El liderazgo es " + this.liderazgo + "su estrategia es " + this.estrategia;
        return super.calcularEficiencia();
    }
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.calcularEficiencia());
        sb.append("Cod Comandante:").append(this.codComandante).append("\n");
        sb.append("Estrategia:").append(this.estrategia).append("\n");
        sb.append("Liderazgo:").append(this.liderazgo).append("\n");

        return sb.toString();
    }
}
