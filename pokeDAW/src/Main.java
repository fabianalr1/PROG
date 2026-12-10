import java.util.Scanner;

public class Main {

    // Scanner para leer los datos que introduce el usuario
    private Scanner sc;

    // Objeto que gestiona los Pokemon y entrenadores
    private PokeDaw pokeDaw;

    // Constructor
    public Main() {

        sc = new Scanner(System.in);
        pokeDaw = null;
    }

    // METODO MAIN: inicia el programa
    public static void main(String[] args) {

        Main gestion = new Main();

        gestion.iniciar();
    }

    // MENU PRINCIPAL
    public void iniciar() {

        String op = "";

        do {

            IO.println("===== MENU POKEDAW =====");
            IO.println("1. Crear PokeDaw");
            IO.println("2. Registrar Pokemon");
            IO.println("3. Registrar Entrenador");
            IO.println("4. Capturar Pokemon");
            IO.println("5. Liberar Pokemon");
            IO.println("6. Dar de baja Pokemon");
            IO.println("7. Dar de baja Entrenador");
            IO.println("8. Mostrar Pokemon");
            IO.println("9. Mostrar Entrenadores");
            IO.println("0. Salir");

            IO.println("Elige una opcion: ");
            op = sc.nextLine();

            // Ejecutamos la opcion elegida
            switch (op) {

                case "1" -> {

                    pokeDaw = new PokeDaw();

                    IO.println("PokeDaw creado correctamente.");
                }

                case "2" -> {

                    if (pokeDaw != null) {
                        registrarPokemon();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "3" -> {

                    if (pokeDaw != null) {
                        registrarEntrenador();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "4" -> {

                    if (pokeDaw != null) {
                        capturarPokemon();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "5" -> {

                    if (pokeDaw != null) {
                        liberarPokemon();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "6" -> {

                    if (pokeDaw != null) {
                        darBajaPokemon();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "7" -> {

                    if (pokeDaw != null) {
                        darBajaEntrenador();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "8" -> {

                    if (pokeDaw != null) {
                        pokeDaw.mostrarPokemon();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "9" -> {

                    if (pokeDaw != null) {
                        pokeDaw.mostrarEntrenadores();
                    } else {
                        IO.println("Primero debes crear PokeDaw.");
                    }
                }

                case "0" -> IO.println("Saliendo del programa...");

                default -> IO.println("Opcion incorrecta.");
            }

        } while (!op.equals("0"));
    }

    // REGISTRAR POKEMON
    private void registrarPokemon() {

        IO.println("1. Pokemon de fuego");
        IO.println("2. Pokemon de agua");

        IO.println("Elige el tipo: ");
        String tipo = sc.nextLine();

        IO.println("Nombre: ");
        String nombre = sc.nextLine();

        IO.println("Nivel: ");
        int nivel = Integer.parseInt(sc.nextLine());

        Pokemon pokemon = null;

        // Creamos un objeto de la clase hija elegida
        switch (tipo) {

            case "1" -> {

                IO.println("Temperatura: ");
                int temperatura = Integer.parseInt(sc.nextLine());

                pokemon = new PokemonFuego(nombre, nivel, temperatura);
            }

            case "2" -> {

                IO.println("Presion: ");
                int presion = Integer.parseInt(sc.nextLine());

                pokemon = new PokemonAgua(nombre, nivel, presion);
            }

            default -> IO.println("Tipo incorrecto.");
        }

        // Si se ha creado un Pokemon, intentamos registrarlo
        if (pokemon != null) {

            if (pokeDaw.registrarPokemon(pokemon)) {

                IO.println("Pokemon registrado correctamente.");
                IO.println(pokemon);

            } else {

                IO.println("No se ha podido registrar.");
            }
        }
    }

    // REGISTRAR ENTRENADOR
    private void registrarEntrenador() {

        IO.println("DNI: ");
        String dni = sc.nextLine();

        IO.println("Nombre: ");
        String nombre = sc.nextLine();

        IO.println("Edad: ");
        int edad = Integer.parseInt(sc.nextLine());

        // El constructor recibe primero DNI, despues nombre y edad
        Entrenador entrenador = new Entrenador(dni, nombre, edad);

        if (pokeDaw.registrarEntrenador(entrenador)) {

            IO.println("Entrenador registrado correctamente.");

        } else {

            IO.println("No se ha podido registrar.");
        }
    }

    // CAPTURAR POKEMON
    private void capturarPokemon() {

        IO.println("Codigo del Pokemon: ");
        String codigo = sc.nextLine();

        IO.println("DNI del entrenador: ");
        String dni = sc.nextLine();

        // Buscamos las posiciones de los objetos
        int posPokemon = pokeDaw.buscarPokemonCodigo(codigo);
        int posEntrenador = pokeDaw.buscarEntrenadorDni(dni);

        if (posPokemon != -1 && posEntrenador != -1) {

            // Recuperamos los objetos de los arrays
            Pokemon pokemon = pokeDaw.getPokemon(posPokemon);
            Entrenador entrenador = pokeDaw.getEntrenador(posEntrenador);

            if (pokeDaw.capturarPokemon(pokemon, entrenador)) {

                IO.println("Pokemon capturado correctamente.");

            } else {

                IO.println("No se ha podido capturar.");
            }

        } else {

            IO.println("Pokemon o entrenador no encontrado.");
        }
    }

    // LIBERAR POKEMON
    private void liberarPokemon() {

        IO.println("Codigo del Pokemon: ");
        String codigo = sc.nextLine();

        IO.println("DNI del entrenador: ");
        String dni = sc.nextLine();

        int posPokemon = pokeDaw.buscarPokemonCodigo(codigo);
        int posEntrenador = pokeDaw.buscarEntrenadorDni(dni);

        if (posPokemon != -1 && posEntrenador != -1) {

            Pokemon pokemon = pokeDaw.getPokemon(posPokemon);
            Entrenador entrenador = pokeDaw.getEntrenador(posEntrenador);

            if (pokeDaw.liberarPokemon(pokemon, entrenador)) {

                IO.println("Pokemon liberado correctamente.");

            } else {

                IO.println("No se ha podido liberar.");
            }

        } else {

            IO.println("Pokemon o entrenador no encontrado.");
        }
    }

    // DAR DE BAJA POKEMON
    private void darBajaPokemon() {

        IO.println("Codigo del Pokemon: ");
        String codigo = sc.nextLine();

        int posicion = pokeDaw.buscarPokemonCodigo(codigo);

        if (posicion != -1) {

            Pokemon pokemon = pokeDaw.getPokemon(posicion);

            if (pokeDaw.darBajaPokemon(pokemon)) {

                IO.println("Pokemon dado de baja.");

            } else {

                IO.println("No se ha podido dar de baja.");
            }

        } else {

            IO.println("Pokemon no encontrado.");
        }
    }

    // DAR DE BAJA ENTRENADOR
    private void darBajaEntrenador() {

        IO.print("DNI del entrenador: ");
        String dni = sc.nextLine();

        int posicion = pokeDaw.buscarEntrenadorDni(dni);

        if (posicion != -1) {

            Entrenador entrenador = pokeDaw.getEntrenador(posicion);

            if (pokeDaw.darBajaEntrenador(entrenador)) {

                IO.println("Entrenador dado de baja.");

            } else {

                IO.println("No se ha podido dar de baja.");
            }

        } else {

            IO.println("Entrenador no encontrado.");
        }
    }
}

