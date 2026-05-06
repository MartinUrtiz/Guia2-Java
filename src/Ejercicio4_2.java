import java.util.TreeMap;

public class Ejercicio4_2 {
    public static void main(String[] args) {

        // Crear TreeMap que asocia ID (Integer) con nombre (String)
        TreeMap<Integer, String> usuarios = new TreeMap<>();

        // Agregar entradas en orden desordenado intencionalmente
        usuarios.put(3, "Martín");
        usuarios.put(1, "Juan");
        usuarios.put(5, "Matias");
        usuarios.put(2, "Lionel");
        usuarios.put(4, "Diego");
        System.out.println("TreeMap inicial: " + usuarios);

        // READ - Recuperar un nombre por su ID con get()
        String nombre = usuarios.get(2);
        System.out.println("\nUsuario con ID 2: " + nombre);

        // UPDATE - Actualizar un nombre existente con replace()
        usuarios.replace(2, "Marcelo");
        System.out.println("Después de actualizar ID 2: " + usuarios);

        // DELETE - Eliminar un registro con remove()
        usuarios.remove(5);
        System.out.println("Después de eliminar ID 5: " + usuarios);

        // Recorrer todas las claves con keySet()
        System.out.println("\nRecorriendo claves ordenadas:");
        for (Integer id : usuarios.keySet()) {
            System.out.println("  ID: " + id + " = " + usuarios.get(id));
        }
    }
}