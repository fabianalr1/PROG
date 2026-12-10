
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class PokeDaw {

    // Arrays donde guardamos los Pokemon y entrenadores
    private Pokemon[] pokemonRegistrados;
    private Entrenador[] entrenadoresRegistrados;

    // Contadores
    private int contadorPokemon;
    private int contadorEntrenadores;

    // Constructor
    public PokeDaw() {

        pokemonRegistrados = new Pokemon[100];
        entrenadoresRegistrados = new Entrenador[100];

        contadorPokemon = 0;
        contadorEntrenadores = 0;
    }

    // REGISTRAR POKEMON
    public boolean registrarPokemon(Pokemon pokemon) {

        boolean registrado = false;

        if (pokemon != null) {

            // Comprobamos si ya existe el codigo
            int posicion = buscarPokemonCodigo(pokemon.getCodigo());

            if (posicion == -1 && pokemon.getFechaBaja() == null) {

                // Si el array esta lleno, lo ampliamos
                if (contadorPokemon == pokemonRegistrados.length) {
                    aumentarPokemon();
                }

                pokemonRegistrados[contadorPokemon] = pokemon;

                contadorPokemon++;

                registrado = true;
            }
        }

        return registrado;
    }

    // BUSCAR POKEMON POR CODIGO
    public int buscarPokemonCodigo(String codigo) {

        int posicion = -1;

        for (int i = 0; i < contadorPokemon; i++) {

            if (pokemonRegistrados[i].getCodigo().equalsIgnoreCase(codigo)) {

                posicion = i;
                break;
            }
        }

        return posicion;
    }

    // REGISTRAR ENTRENADOR
    public boolean registrarEntrenador(Entrenador entrenador) {

        boolean registrado = false;

        if (entrenador != null) {

            // Comprobamos si ya existe el DNI
            int posicion = buscarEntrenadorDni(entrenador.getDni());

            if (posicion == -1) {

                if (contadorEntrenadores == entrenadoresRegistrados.length) {
                    aumentarEntrenadores();
                }

                entrenadoresRegistrados[contadorEntrenadores] = entrenador;

                contadorEntrenadores++;

                registrado = true;
            }
        }

        return registrado;
    }

    // BUSCAR ENTRENADOR POR DNI
    public int buscarEntrenadorDni(String dni) {

        int posicion = -1;

        for (int i = 0; i < contadorEntrenadores; i++) {

            if (entrenadoresRegistrados[i].getDni().equalsIgnoreCase(dni)) {

                posicion = i;
                break;
            }
        }

        return posicion;
    }

    // CAPTURAR POKEMON
    public boolean capturarPokemon(Pokemon pokemon, Entrenador entrenador) {

        boolean capturado = false;

        if (pokemon != null && entrenador != null) {

            int posPokemon = buscarPokemonCodigo(pokemon.getCodigo());
            int posEntrenador = buscarEntrenadorDni(entrenador.getDni());

            if (posPokemon != -1 && posEntrenador != -1) {

                // Comprobamos que el Pokemon este disponible
                if (!pokemon.isCapturado() && pokemon.getFechaBaja() == null) {

                    // Comprobamos que el entrenador este activo
                    if (entrenador.getFechaBaja() == null) {

                        // Lo añadimos al array del entrenador
                        entrenador.capturarPokemon(pokemon);

                        pokemon.setCapturado(true);

                        // Guardamos la fecha y hora
                        pokemon.setFechaCaptura(LocalDateTime.now());

                        capturado = true;
                    }
                }
            }
        }

        return capturado;
    }

    // LIBERAR POKEMON
    public boolean liberarPokemon(Pokemon pokemon, Entrenador entrenador) {

        boolean liberado = false;

        if (pokemon != null && entrenador != null) {

            int posPokemon = buscarPokemonCodigo(pokemon.getCodigo());
            int posEntrenador = buscarEntrenadorDni(entrenador.getDni());

            if (posPokemon != -1 && posEntrenador != -1) {

                if (pokemon.isCapturado()) {

                    // Comprobamos que exista la fecha de captura
                    if (pokemon.getFechaCaptura() != null) {

                        // Comprobamos que no hayan pasado 48 horas
                        if (LocalDateTime.now().isBefore(
                                pokemon.getFechaCaptura().plusHours(48))) {

                            // Lo quitamos del array del entrenador
                            if (entrenador.liberarPokemon(pokemon)) {

                                pokemon.setCapturado(false);
                                pokemon.setFechaCaptura(null);

                                liberado = true;
                            }
                        }
                    }
                }
            }
        }

        return liberado;
    }

    // DAR DE BAJA UN POKEMON
    public boolean darBajaPokemon(Pokemon pokemon) {

        boolean baja = false;

        if (pokemon != null) {

            int posicion = buscarPokemonCodigo(pokemon.getCodigo());

            if (posicion != -1) {

                if (!pokemon.isCapturado() && pokemon.getFechaBaja() == null) {

                    pokemon.setFechaBaja(LocalDate.now());

                    baja = true;
                }
            }
        }

        return baja;
    }

    // DAR DE BAJA UN ENTRENADOR
    public boolean darBajaEntrenador(Entrenador entrenador) {

        boolean baja = false;

        if (entrenador != null) {

            int posicion = buscarEntrenadorDni(entrenador.getDni());

            if (posicion != -1) {

                // Solo puede darse de baja si no tiene Pokemon
                if (!entrenador.tienePokemonCapturados()
                        && entrenador.getFechaBaja() == null) {

                    entrenador.setFechaBaja(LocalDate.now());

                    baja = true;
                }
            }
        }

        return baja;
    }

    // OBTENER POKEMON POR POSICION
    public Pokemon getPokemon(int posicion) {

        return pokemonRegistrados[posicion];
    }

    // OBTENER ENTRENADOR POR POSICION
    public Entrenador getEntrenador(int posicion) {

        return entrenadoresRegistrados[posicion];
    }

    // MOSTRAR POKEMON
    public void mostrarPokemon() {

        if (contadorPokemon > 0) {

            for (int i = 0; i < contadorPokemon; i++) {

                System.out.println(pokemonRegistrados[i]);
                System.out.println("----------------------");
            }

        } else {

            System.out.println("NO HAY POKEMON REGISTRADOS");
        }
    }

    // MOSTRAR ENTRENADORES
    public void mostrarEntrenadores() {

        if (contadorEntrenadores > 0) {

            for (int i = 0; i < contadorEntrenadores; i++) {

                System.out.println(entrenadoresRegistrados[i]);

                // Mostramos tambien sus Pokemon
                System.out.println(entrenadoresRegistrados[i]
                        .mostrarPokemonCapturados());

                System.out.println("----------------------");
            }

        } else {

            System.out.println("NO HAY ENTRENADORES REGISTRADOS");
        }
    }

    // AUMENTAR ARRAY DE POKEMON
    private void aumentarPokemon() {

        pokemonRegistrados = Arrays.copyOf(
                pokemonRegistrados,
                pokemonRegistrados.length * 2
        );
    }

    // AUMENTAR ARRAY DE ENTRENADORES
    private void aumentarEntrenadores() {

        entrenadoresRegistrados = Arrays.copyOf(
                entrenadoresRegistrados,
                entrenadoresRegistrados.length * 2
        );
    }
}