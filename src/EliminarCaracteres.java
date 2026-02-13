import java.util.*;

public class EliminarCaracteres {
    public static void main(String[] args) {

        // Creo una lista con varias palabras
        List<String> lista = new ArrayList<>(Arrays.asList("Sol", "Casa", "Mar", "Perro"));

        // Creo un Iterator para poder recorrer la lista
        Iterator<String> it = lista.iterator();

        // Recorro la lista mientras haya elementos
        while (it.hasNext()) {

            // Obtengo la siguiente palabra
            String palabra = it.next();

            // Compruebo si la palabra tiene menos de 4 caracteres
            if (palabra.length() < 4) {

                // Si tiene menos de 4 caracteres, la elimino usando el iterator
                // Así evito errores al modificar la lista mientras la recorro
                it.remove();
            }
        }
        // Muestro la lista final (solo quedarán las palabras con 4 o más caracteres)
        System.out.println(lista);
    }
}
