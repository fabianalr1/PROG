
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class Entrenador {

    // Formato de fecha
    private final DateTimeFormatter dtf =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Atributos del entrenador
    private String dni;
    private String nombre;
    private int edad;

    private LocalDate fechaAlta;
    private LocalDate fechaBaja;

    // Array de Pokemon capturados
    private Pokemon[] pokemonCapturados;

    // Contador de Pokemon guardados
    private int numPokemon;

    // Constructor
    public Entrenador(String dni, String nombre, int edad) {

        this.dni = dni;
        this.nombre = nombre;
        this.edad = edad;

        this.fechaAlta = LocalDate.now();
        this.fechaBaja = null;

        pokemonCapturados = new Pokemon[10];
        numPokemon = 0;
    }

    // GETTERS

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    // SETTER

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    // Comprobar si tiene Pokemon capturados
    public boolean tienePokemonCapturados() {

        return numPokemon > 0;
    }

    // Añadir Pokemon al array
    public void capturarPokemon(Pokemon pokemon) {

        if (pokemon != null) {

            // Si el array esta lleno, lo ampliamos
            if (numPokemon == pokemonCapturados.length) {
                aumentarPokemon();
            }

            // Guardamos el Pokemon
            pokemonCapturados[numPokemon] = pokemon;

            numPokemon++;
        }
    }

    // Eliminar Pokemon del array
    public boolean liberarPokemon(Pokemon pokemon) {

        boolean liberado = false;

        int posicion = buscarPokemon(pokemon);

        if (posicion != -1) {

            // Movemos los Pokemon posteriores una posicion atras
            for (int i = posicion; i < numPokemon - 1; i++) {

                pokemonCapturados[i] = pokemonCapturados[i + 1];
            }

            // Dejamos vacia la ultima posicion
            pokemonCapturados[numPokemon - 1] = null;

            numPokemon--;

            liberado = true;
        }

        return liberado;
    }

    // Buscar Pokemon por su codigo
    public int buscarPokemon(Pokemon pokemon) {

        int posicion = -1;

        if (pokemon != null) {

            for (int i = 0; i < numPokemon; i++) {

                if (pokemonCapturados[i].getCodigo()
                        .equalsIgnoreCase(pokemon.getCodigo())) {

                    posicion = i;
                    break;
                }
            }
        }

        return posicion;
    }

    // Ampliar el array duplicando su tamaño
    private void aumentarPokemon() {

        pokemonCapturados = Arrays.copyOf(
                pokemonCapturados,
                pokemonCapturados.length * 2
        );
    }

    // Mostrar Pokemon capturados
    public String mostrarPokemonCapturados() {

        StringBuilder sb = new StringBuilder();

        if (numPokemon > 0) {

            for (int i = 0; i < numPokemon; i++) {

                sb.append(pokemonCapturados[i].toString());
                sb.append("\n------------------\n");
            }

        } else {

            sb.append("NO HAY POKEMON CAPTURADOS");
        }

        return sb.toString();
    }

    // Mostrar informacion del entrenador
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("DNI: ").append(dni).append("\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Edad: ").append(edad).append("\n");

        sb.append("Fecha alta: ")
                .append(fechaAlta.format(dtf)).append("\n");

        sb.append("Fecha baja: ");

        if (fechaBaja != null) {
            sb.append(fechaBaja.format(dtf));
        } else {
            sb.append("No tiene");
        }

        sb.append("\nPokemon capturados: ").append(numPokemon);

        return sb.toString();
    }
}
