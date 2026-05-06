import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio5_2 {
    public static void main(String[] args) {

        // Crear lista de empleados
        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Diego", 66));
        empleados.add(new Empleado("Juan", 21));
        empleados.add(new Empleado("Martín", 22));
        empleados.add(new Empleado("Lionel", 39));

        System.out.println("Lista original:");
        for (Empleado e : empleados) {
            System.out.println("  " + e);
        }

        // Ordenar por edad (orden natural de Comparable)
        Collections.sort(empleados);
        System.out.println("\nOrdenada por edad (Comparable):");
        for (Empleado e : empleados) {
            System.out.println("  " + e);
        }

        // Ordenar por nombre (orden personalizado de Comparator)
        Collections.sort(empleados, new CompararPorNombre());
        System.out.println("\nOrdenada por nombre (Comparator):");
        for (Empleado e : empleados) {
            System.out.println("  " + e);
        }
    }
}