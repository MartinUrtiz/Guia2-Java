import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio5_1 {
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

        // Ordenar usando el orden natural definido en compareTo()
        Collections.sort(empleados);

        System.out.println("\nLista ordenada por edad:");
        for (Empleado e : empleados) {
            System.out.println("  " + e);
        }
    }
}