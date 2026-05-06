import java.util.Arrays;

public class Ejercicio1_2 {
    public static void main(String[] args) {
        // Crear arreglo de Strings desordenados
        String[] nombres = {"Marcelo", "Santiago", "Martín", "Lionel", "Juan"};

        System.out.println("Arreglo original:");
        for (String nombre : nombres) {
            System.out.println("  " + nombre);
        }

        // Ordenar con Arrays.sort()
        Arrays.sort(nombres);

        System.out.println("\nArreglo ordenado:");
        for (String nombre : nombres) {
            System.out.println("  " + nombre);
        }

        // Buscar un nombre con Arrays.binarySearch()
        String buscar = "Carlos";
        int posicion = Arrays.binarySearch(nombres, buscar);

        System.out.println("\nBuscando: " + buscar);
        if (posicion >= 0) {
            System.out.println("Encontrado en la posición: " + posicion);
        } else {
            System.out.println("No encontrado.");
        }
    }
}