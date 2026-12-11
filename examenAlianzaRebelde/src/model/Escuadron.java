package model;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;

public class Escuadron {
    private String nombreEscuadron;
    private final String codigo;
    private LocalDate fechaCreacion;
    private Comandante comandante;
    private Piloto[] maxPilotos;
    private Piloto [] pilotos;

    private int contEscuadron = 0;

    public Escuadron(String nombreEscuadron, String codigo, LocalDate fechaCreacion,
                     Comandante comandante, int maxPilotos, Piloto[] pilotos) {
        if (codigo == null || !codigo.matches("ESC-%05d")){
            throw new IllegalArgumentException("Código no válido");
        }
        this.nombreEscuadron = nombreEscuadron;
        this.codigo = codigo;
        this.fechaCreacion = fechaCreacion;
        this.comandante = comandante;
        this.pilotos = pilotos;
    }

    public String getNombreEscuadron() {
        return nombreEscuadron;
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public Comandante getComandante() {
        return comandante;
    }

    public Piloto[] getMaxPilotos() {
        return maxPilotos;
    }

    public Piloto[] getPilotos() {
        return pilotos;
    }

    public void setPilotos(Piloto[] pilotos) {
        this.pilotos = pilotos;
    }

    public void setMaxPilotos(Piloto [] pilotos){
        this.maxPilotos = Arrays.copyOf( pilotos , pilotos.length);
    }
    public boolean asignarPiloto (Piloto p){
        if ((p != null) && asignarPiloto(p) && (p.getIndicativo() == null)) {
        }
        return false;
    }


    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Nombre Escuadron:'").append(this.nombreEscuadron).append("\n");
        sb.append("Codigo:").append(this.codigo).append("\n");
        sb.append("Fecha Creación:").append(this.fechaCreacion).append("\n");
        sb.append("Comandante:").append(this.comandante).append("\n");
        sb.append("Max Pilotos:").append(Arrays.toString(this.maxPilotos)).append("\n");
        sb.append("Pilotos:").append(Arrays.toString(this.pilotos)).append("\n");

        return sb.toString();
    }
}