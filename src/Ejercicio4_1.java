import java.util.HashMap;

public class Ejercicio4_1 {
    public static void main(String[] args) {

        // Crear HashMap que asocia ID (Integer) con nombre (String)
        HashMap<Integer, String> usuarios = new HashMap<>();

        // Agregar entradas con put()
        usuarios.put(1, "Lionel");
        usuarios.put(2, "Juan");
        usuarios.put(3, "Martín");
        System.out.println("HashMap inicial: " + usuarios);

        // READ - Recuperar un nombre por su ID con get()
        String nombre = usuarios.get(2);
        System.out.println("\nUsuario con ID 2: " + nombre);

        // UPDATE - Actualizar un nombre existente con replace()
        usuarios.replace(2, "Matias");
        System.out.println("Después de actualizar ID 2: " + usuarios);

        // DELETE - Eliminar un registro con remove()
        usuarios.remove(3);
        System.out.println("Después de eliminar ID 3: " + usuarios);
    }
}