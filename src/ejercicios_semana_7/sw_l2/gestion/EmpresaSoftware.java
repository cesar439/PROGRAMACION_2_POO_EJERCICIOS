package ejercicios_semana_7.sw_l2.gestion;

import ejercicios_semana_7.sw_l2.modelo.Proyecto;

import java.util.ArrayList;

public class EmpresaSoftware {
    private ArrayList<Proyecto> proyectos;

    public EmpresaSoftware() {
        this.proyectos = new ArrayList<>();
    }

    public void agregarProyecto(Proyecto p) { proyectos.add(p); }

    public Proyecto buscarProyecto(String codigo) {
        for (Proyecto p : proyectos) {
            if (p.getCodigo().equals(codigo)) return p;
        }
        return null;
    }

    public boolean eliminarProyecto(String codigo) {
        Proyecto p = buscarProyecto(codigo);
        return p != null && proyectos.remove(p);
    }

    public double calcularPresupuestoTotal() {
        double total = 0;
        for (Proyecto p : proyectos) total += p.getPresupuesto();
        return total;
    }

    public Proyecto obtenerMayorPresupuesto() {
        Proyecto mayor = null;
        for (Proyecto p : proyectos) {
            if (mayor == null || p.getPresupuesto() > mayor.getPresupuesto()) mayor = p;
        }
        return mayor;
    }

    public String mostrarProyectos() {
        String res = "";
        for (Proyecto p : proyectos) res += p.mostrarInformacion() + "\n";
        return res;
    }
}