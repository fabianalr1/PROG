package model;
import java.util.Scanner;

public class MiUtils {

    private static final Scanner sc = new Scanner(System.in);

    // Lee un texto introducido por teclado.
    public static String leerTextoPantalla(String mensaje) {
        System.out.println(mensaje);
        return sc.nextLine();
    }

    // Comprueba si un texto cumple una expresión regular.
    public static boolean comprobarPatron(String texto, String patron) {
        return texto.matches(patron);
    }

    // Repite la lectura hasta que el texto sea válido.
    public static String comprobarPatronRepetidamente(
            String mensaje, String patron) {

        String texto;

        do {
            texto = leerTextoPantalla(mensaje);

            if (!comprobarPatron(texto, patron)) {
                System.out.println("Formato incorrecto.");
            }

        } while (!comprobarPatron(texto, patron));

        return texto;
    }

    // Muestra un menú y devuelve la opción elegida.
    public static String generarMenuOpciones(String[] opciones) {

        System.out.println("\n--- MENÚ VIDEODAW ---");

        for (String opcion : opciones) {
            System.out.println(opcion);
        }

        return leerTextoPantalla("Seleccione una opción:");
    }
}