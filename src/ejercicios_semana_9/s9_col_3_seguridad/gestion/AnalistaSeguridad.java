package ejercicios_semana_9.s9_col_3_seguridad.gestion;

import ejercicios_semana_9.s9_col_3_seguridad.modelo.Amenaza;
import java.util.ArrayList;

public class AnalistaSeguridad {
    private String nombre;
    private ArrayList<Amenaza> amenazas = new ArrayList<>();

    public AnalistaSeguridad(String nombre) { this.nombre = nombre; }
    public void registrarAmenaza(Amenaza a) { amenazas.add(a); }

    public boolean existeTipo(String tipo) {
        for (Amenaza a : amenazas) if (a.getTipo().equalsIgnoreCase(tipo)) return true;
        return false;
    }

    public String mostrarReporte() {
        String res = "Analista: " + nombre + "\n";
        for (Amenaza a : amenazas) res += "- " + a.mostrarInfo() + "\n";
        return res;
    }
}