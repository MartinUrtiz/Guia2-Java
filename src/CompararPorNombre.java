import java.util.Comparator;

public class CompararPorNombre implements Comparator<Empleado> {
    // Ordenar alfabéticamente por nombre
    @Override
    public int compare(Empleado e1, Empleado e2) {
        return e1.nombre.compareTo(e2.nombre);
    }
}
