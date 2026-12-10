
public class PokemonFuego extends Pokemon {

    // Atributo propio de los Pokemon de fuego
    private int temperatura;

    // Constructor
    public PokemonFuego(String nombre, int nivel, int temperatura) {

        // Llamamos al constructor de la clase padre
        super(nombre, nivel, GeneroPokemon.FUEGO);

        this.temperatura = temperatura;
    }

    // Getter
    public int getTemperatura() {
        return temperatura;
    }

    // Implementamos el metodo abstracto de Pokemon
    @Override
    public void atacar() {

        System.out.println("El Pokemon de fuego utiliza un ataque de fuego.");
    }

    // Mostrar informacion
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append(super.toString());
        sb.append("\nTemperatura: ").append(temperatura);

        return sb.toString();
    }
}
