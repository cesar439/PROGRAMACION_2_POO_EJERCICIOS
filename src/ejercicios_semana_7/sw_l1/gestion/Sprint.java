package ejercicios_semana_7.sw_l1.gestion;
import ejercicios_semana_7.sw_l1.modelo.*;
import java.util.ArrayList;

public class Sprint {
    private ArrayList<Tarea> tareas;

    public Sprint() {
        this.tareas = new ArrayList<>();
    }

    public boolean crearTarea(String codigo, String titulo, double horas) {
        if (buscarTarea(codigo) != null) return false;
        tareas.add(new Tarea(codigo, titulo, horas));
        return true;
    }

    public Tarea buscarTarea(String codigo) {
        for (Tarea t : tareas) {
            if (t.getCodigo().equals(codigo)) return t;
        }
        return null;
    }

    public boolean completarTarea(String codigo) {
        Tarea t = buscarTarea(codigo);
        if (t != null) {
            t.setCompletada(true);
            return true;
        }
        return false;
    }

    public int contarCompletadas() {
        int c = 0;
        for (Tarea t : tareas) if (t.isCompletada()) c++;
        return c;
    }

    public double calcularHorasPendientes() {
        double total = 0;
        for (Tarea t : tareas) if (!t.isCompletada()) total += t.getHoras();
        return total;
    }

    public String mostrarTareas() {
        String res = "";
        for (Tarea t : tareas) res += t.mostrarInformacion() + "\n";
        return res;
    }
}