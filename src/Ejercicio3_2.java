import java.util.ArrayDeque;

public class Ejercicio3_2 {
    public static void main(String[] args) {

        // Crear un ArrayDeque
        ArrayDeque<String> deque = new ArrayDeque<>();

        // Agregar elementos al FINAL con addLast()
        deque.addLast("Elemento B");
        deque.addLast("Elemento C");
        System.out.println("Después de addLast x2: " + deque);

        // Agregar elementos al INICIO con addFirst()
        deque.addFirst("Elemento A");
        System.out.println("Después de addFirst: " + deque);

        // Agregar otro al final
        deque.addLast("Elemento D");
        System.out.println("Después de otro addLast: " + deque);

        System.out.println("\n--- Eliminando extremos ---");

        // Recuperar y eliminar el primero con removeFirst()
        String primero = deque.removeFirst();
        System.out.println("Eliminado del inicio: " + primero);
        System.out.println("Deque actual: " + deque);

        // Recuperar y eliminar el último con removeLast()
        String ultimo = deque.removeLast();
        System.out.println("Eliminado del final: " + ultimo);
        System.out.println("Deque actual: " + deque);
    }
}