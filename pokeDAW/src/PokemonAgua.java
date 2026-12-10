
public class PokemonAgua extends Pokemon {

    // Atributo propio de los Pokemon de agua
    private int presion;

    // Constructor
    public PokemonAgua(String nombre, int nivel, int presion) {

        // Llamamos al constructor de la clase padre
        super(nombre, nivel, GeneroPokemon.AGUA);

        this.presion = presion;
    }

    // Getter
    public int getPresion() {
        return presion;
    }

    // Implementamos el metodo abstracto
    @Override
    public void atacar() {

        System.out.println("El Pokemon de agua utiliza un ataque de agua.");
    }

    // Mostrar informacion
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append(super.toString());
        sb.append("\nPresion: ").append(presion);

        return sb.toString();
    }
}