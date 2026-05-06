public class Ejercicio1_1 {
    public static void main(String[] args) {
        // Crear arreglo de 5 enteros
        int[] numeros = new int[5];

        // Asignar valores a cada posición
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        // Actualizar el tercer elemento (índice 2)
        numeros[2] = 99;

        // Recuperar el último elemento usando .length
        int ultimo = numeros[numeros.length - 1];

        // Mostrar resultados
        System.out.println("Arreglo completo:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("  numeros[" + i + "] = " + numeros[i]);
        }
        System.out.println("Último elemento: " + ultimo);
    }
}