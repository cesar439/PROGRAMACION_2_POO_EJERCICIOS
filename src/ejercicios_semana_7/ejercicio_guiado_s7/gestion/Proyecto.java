package ejercicios_semana_7.ejercicio_guiado_s7.gestion;

import ejercicios_semana_7.ejercicio_guiado_s7.modelo.Desarrollador;

import java.util.ArrayList;

public class Proyecto {
    private String nombre;
    private ArrayList<Desarrollador> desarrolladores;

    public Proyecto(String nombre) {
        this.nombre = nombre;
        this.desarrolladores = new ArrayList<>();
    }

    public void agregarDesarrollador(Desarrollador desarrollador) {
        desarrolladores.add(desarrollador);
    }

    public Desarrollador buscarDesarrollador(String identificacion) {
        for (Desarrollador d : desarrolladores) {
            if (d.getIdentificacion().equals(identificacion)) return d;
        }
        return null;
    }

    public boolean eliminarDesarrollador(String identificacion) {
        Desarrollador d = buscarDesarrollador(identificacion);
        return d != null && desarrolladores.remove(d);
    }

    public double calcularTotalHoras() {
        double total = 0;
        for (Desarrollador d : desarrolladores) total += d.getHorasAsignadas();
        return total;
    }

    public Desarrollador obtenerMayorCarga() {
        Desarrollador mayor = null;
        for (Desarrollador d : desarrolladores) {
            if (mayor == null || d.getHorasAsignadas() > mayor.getHorasAsignadas()) mayor = d;
        }
        return mayor;
    }

    public String mostrarEquipo() {
        String res = "Proyecto: " + nombre + "\n";
        for (Desarrollador d : desarrolladores) res += d.mostrarInformacion() + "\n";
        return res;
    }
}