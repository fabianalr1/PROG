import model.Cliente;
import model.Genero;
import model.MiUtils;

void main() {
    final String DNIPattern = "[0-9]{8}[A-Za-z]";


    String opcion = "8";
    String [] opciones = {"1. Crear y registrar VideoClub en la franquicia, 2. Registrar película en videoclub," +
            "3. Crear y registrar cliente en videoclub, 4. Alquilar película, 5. Devolver película," +
            "6. Dar de baja cliente, 7. Dar de baja película, 8. Salir"};

    do {
        opcion = MiUtils.generarMenuOpciones(opciones);

        switch (opcion){
            case "1" ->
            {
                IO.println();
            }
            case "2" ->
            {
                IO.println();
            }
            case "3" ->
            {
                IO.println();
            }
            case "4" ->
            {
                IO.println();
            }
            case "5" ->
            {
                IO.println();
            }
            case "7" ->
            {
                IO.println();
            }
            case "8" ->
            {
                IO.println();
            }
            default ->
            {
                IO.println("Por favor, escoja una opción correcta");
            }

        }
    }while (!opcion.equals("8"));
}
