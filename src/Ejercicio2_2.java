import java.util.List;
import java.util.LinkedList;

public class Ejercicio2_2 {
    public static void main(String[] args) {

        // Crear lista INMUTABLE con List.of()
        List<String> listaInmutable = List.of("Lunes", "Martes", "Miércoles", "Jueves");
        System.out.println("Lista inmutable: " + listaInmutable);

        // Intentar agregar un elemento → lanza UnsupportedOperationException
        try {
            listaInmutable.add("Viernes");
        } catch (UnsupportedOperationException e) {
            System.out.println("Error esperado: no se puede modificar una lista inmutable.");
        }

        // Pasar la lista inmutable al constructor de LinkedList → ahora es mutable
        LinkedList<String> listaMutable = new LinkedList<>(listaInmutable);
        System.out.println("\nLinkedList inicial: " + listaMutable);

        // Insertar en el medio (índice 2)
        listaMutable.add(2, "Fin de semana");
        System.out.println("Después de insertar en el medio: " + listaMutable);

        // Insertar al inicio y al final
        listaMutable.addFirst("Domingo");
        listaMutable.addLast("Sábado");
        System.out.println("Después de insertar al inicio y al final: " + listaMutable);
    }
}