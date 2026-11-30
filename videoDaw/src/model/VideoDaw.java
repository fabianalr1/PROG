package model;
import java.time.LocalDate;
import java.util.Arrays;

public class VideoDaw {

    private final String CIF;
    private String direccion;
    private LocalDate fechaAlta;

    private int numPelicula;
    private int numCliente;
    private Pelicula[] peliculasRegistradas;
    private Cliente[] clientesRegistrados;

    //constructor
    public VideoDaw(String CIF, String direccion, LocalDate fechaAlta){

        this.CIF = CIF;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;
        this.peliculasRegistradas = new Pelicula [0];
        this.clientesRegistrados = new Cliente [0];
    }

    public String getCIF() {
        return this.CIF;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public Pelicula[] getPeliculasRegistradas(){
        return Arrays.copyOf(this.peliculasRegistradas,this.peliculasRegistradas.length);
    }

    public Cliente[] getClientesRegistrados(){
        return Arrays.copyOf(this.clientesRegistrados,this.clientesRegistrados.length);
    }

    public String mostrarPeliculaRegistrada(){
        return this.toString();
    }

    public String mostrarClientesRegistrados(){
        StringBuilder sb = new StringBuilder();
        sb.append("Clientes registrados").append(this.clientesRegistrados).append("\n");

        if (clientesRegistrados.length == 1) {
            sb.append("No hay clientes registrados");
        }else {
            for (int i = 0; i <clientesRegistrados.length; i++){
                sb.append(clientesRegistrados[i].mostrarInfoCliente());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String mostrarPeliculasRegistradas(){
        StringBuilder sb = new StringBuilder();
        sb.append("Peliculas registradas").append(this.peliculasRegistradas).append("\n");

        if (peliculasRegistradas.length == 1) {
            sb.append("No hay peliculas registradas");
        }else {
            for (int j = 0; j < peliculasRegistradas.length; j++){
                sb.append(peliculasRegistradas[j].mostrarInfoPelicula());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public boolean darAltaCliente(){
        if (this.fechaAlta != null || peliculasRegistradas.length > 0 ){
            return false;
        }
        this.fechaAlta = LocalDate.now();
        return true;
    }

    private void ampliarDimensionCliente(){
        Cliente [] clientesAux = new Cliente[this.clientesRegistrados.length+100];
        for (int i = 0; i < clientesRegistrados.length; i++){
            clientesAux[i]=this.clientesRegistrados[i];
        }
        this.clientesRegistrados = clientesAux;
    }

    private void ampliarDimensionPelicula(){
        Pelicula[] peliculasAux = new Pelicula[this.peliculasRegistradas.length+100];
        for (int j = 0; j < peliculasRegistradas.length; j++){
            peliculasAux[j]=this.peliculasRegistradas[j];
        }
        this.peliculasRegistradas = peliculasAux;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("CIF: ").append(CIF).append("\n");
        sb.append("Dirección: ").append(direccion).append("\n");
        sb.append("Fecha Alta: ").append(fechaAlta).append("\n");

        return sb.toString();
    }
}
