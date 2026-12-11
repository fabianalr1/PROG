package model;

import java.time.LocalDate;
import java.util.Arrays;

public class Flota {
    private String nombre;
    private String codigo;
    private LocalDate fechaCreacion;
    private Comandante almirante;
    private int maximoEscuadrones;
    private Escuadron[] escuadrones;
    private Piloto [] reserva;
    private int contadorFlota = 0;

    public Flota(String nombre, String codigo, LocalDate fechaCreacion, Comandante almirante,
                 int maximoEscuadrones, Escuadron[] escuadrones, Piloto[] reserva) {
        this.nombre = nombre;
        this.codigo = String.format("AL-%04d-2x",contadorFlota++);
        this.fechaCreacion = fechaCreacion;
        this.almirante = almirante;
        this.maximoEscuadrones = maximoEscuadrones;
        this.escuadrones = escuadrones;
        this.reserva = reserva;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public LocalDate getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Comandante getAlmirante() {
        return this.almirante;
    }

    public Escuadron[] getEscuadrones() {
        return this.escuadrones;
    }

    public Piloto[] getReserva() {
        return this.reserva;
    }

    public int getMaximoEscuadrones() {
        return this.maximoEscuadrones;
    }

    public boolean registrarEscuadron(){
    }
    public boolean buscarEscuadronPorCodigo(){
    }
    public boolean calcularPersona(){
    }
    public boolean mostrarEstadisticas(){
    }
    public boolean promocionarPiloto(){
    }
    public boolean moverAReserva(){
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Nombre:").append(this.nombre).append("\n");
        sb.append("Código:").append(this.codigo).append("\n");
        sb.append("Fecha Creación:").append(this.fechaCreacion).append("\n");
        sb.append("Almirante:").append(this.almirante).append("\n");
        sb.append("Maximo Escuadrones:").append(this.maximoEscuadrones).append("\n");
        sb.append("Escuadrones:").append(Arrays.toString(this.escuadrones)).append("\n");
        sb.append("Reserva:").append(Arrays.toString(this.reserva)).append("\n");
        sb.append("Contador Flota: ").append(this.contadorFlota).append("\n");

        return sb.toString();
    }
}