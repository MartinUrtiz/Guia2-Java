public class Empleado implements Comparable<Empleado> {

    String nombre;
    int edad;

    // Constructor
    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Ordenar por edad (orden natural)
    @Override
    public int compareTo(Empleado otro) {
        return Integer.compare(this.edad, otro.edad);
    }

    @Override
    public String toString() {
        return nombre + " (edad: " + edad + ")";
    }
}