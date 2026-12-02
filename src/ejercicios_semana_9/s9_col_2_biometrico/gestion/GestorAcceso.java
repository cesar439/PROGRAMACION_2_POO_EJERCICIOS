package ejercicios_semana_9.s9_col_2_biometrico.gestion;

import ejercicios_semana_9.s9_col_2_biometrico.modelo.Empleado;
import java.util.ArrayList;

public class GestorAcceso {
    private ArrayList<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado e) { empleados.add(e); }

    public String mostrarReporte(int umbral) {
        String res = "";
        for (Empleado e : empleados) {
            res += e.mostrarMetodos() + "Supera umbral " + umbral + ": " + e.superaUmbral(umbral) + "\n";
        }
        return res;
    }
}