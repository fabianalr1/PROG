import model.Escuadron;
import model.Flota;
import model.Escuadron;
import model.Piloto;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private static Flota flota;
    public static void main (String[] args){

        String opcion;

        String [] opciones = {
                "1. Crear escuadrón",
                "2. Crear y Asignar piloto a un escuadrón",
                "3. Mostar el número total de personal de la Flota",
                "4. Mostrar información de un escuadrón por código",
                "5. Mostrar información de todos los escuadrones",
                "6. Mostrar información de toda la flota",
                "7. Mostrar estadísticas de la flota",
                "8. Promocionar a un piloto entre todos los escuadrones y la reserva",
                "9. Mover un piloto a la reserva",
                "10. Salir de la aplicación "
        };

        do {
            switch (opcion) {
                case "1" -> ();
                case "2" -> ();
                case "3" -> ();
                case "4" -> ();
                case "5" -> ();
                case "6" -> ();
                case "7" -> ();
                case "8" -> ();
                case "9" -> ();
                case "10" -> IO.println("Fin del programa");

                default -> IO.println("Seleccione una opción correcta");
            }
        } while (!opcion.equals("10"));
    }
    public boolean asignarPiloto (Piloto p){
        if ((p != null) && asignarPiloto(p) && (p.getIndicativo() == null)) {
        }
        return false;
    }
}