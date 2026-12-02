package ejercicios_semana_8.sw_h3.gestion;
import ejercicios_semana_8.sw_h3.modelo.*;
import ejercicios_semana_8.sw_h3.modelo.Archivo;

import java.util.ArrayList;

public class RepositorioArchivos {
    private ArrayList<Archivo> archivos = new ArrayList<>();
    public void agregar(Archivo a) { archivos.add(a); }

    public double sumarEspacioProcesado() {
        double total = 0;
        for (Archivo a : archivos) total += a.calcularEspacioProcesado();
        return total;
    }

    public String listar() {
        String res = "";
        for (Archivo a : archivos) res += a.mostrarInformacion() + "\n";
        return res;
    }
}