import java.util.HashSet;

public class Ejercicio3_1 {
    public static void main(String[] args) {

        // Crear un HashSet de enteros
        HashSet<Integer> conjunto = new HashSet<>();

        // Intentar agregar el mismo número tres veces
        conjunto.add(42);
        conjunto.add(42);
        conjunto.add(42);

        // Verificar que solo se almacenó una vez
        System.out.println("Tamaño del conjunto: " + conjunto.size());

        // Agregar otros números
        conjunto.add(10);
        conjunto.add(7);
        conjunto.add(25);

        System.out.println("Conjunto completo: " + conjunto);

        // Comprobar si un número existe con contains()
        System.out.println("\n¿Contiene el 42? " + conjunto.contains(42));
        System.out.println("¿Contiene el 99? " + conjunto.contains(99));

        // Eliminar el 42 con remove()
        conjunto.remove(42);
        System.out.println("\nDespués de eliminar el 42: " + conjunto);
        System.out.println("¿Contiene el 42 ahora? " + conjunto.contains(42));
    }
}