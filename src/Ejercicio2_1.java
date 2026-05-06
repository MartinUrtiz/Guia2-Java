import java.util.ArrayList;

public class Ejercicio2_1 {
    public static void main(String[] args) {
        // Crear ArrayList de Strings
        ArrayList<String> lista = new ArrayList<>();

        // CREATE - Agregar tres elementos con add()
        lista.add("Manzana");
        lista.add("Banana");
        lista.add("Naranja");
        System.out.println("Lista inicial: " + lista);

        // UPDATE - Actualizar el segundo elemento (índice 1) con set()
        lista.set(1, "Pera");
        System.out.println("Después de actualizar: " + lista);

        // READ - Recuperar el primer elemento con get()
        String primero = lista.get(0);
        System.out.println("Primer elemento: " + primero);

        // DELETE - Eliminar el último elemento con remove()
        lista.remove(lista.size() - 1);
        System.out.println("Después de eliminar el último: " + lista);
    }
}