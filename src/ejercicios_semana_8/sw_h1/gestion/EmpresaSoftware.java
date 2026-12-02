package ejercicios_semana_8.sw_h1.gestion;
import ejercicios_semana_8.sw_h1.modelo.*;
import java.util.ArrayList;

public class EmpresaSoftware {
    private ArrayList<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado e) { empleados.add(e); }

    public double calcularTotalBonos() {
        double total = 0;
        for (Empleado e : empleados) total += e.calcularBono();
        return total;
    }

    public String mostrarEmpleados() {
        String res = "";
        for (Empleado e : empleados) res += e.mostrarInformacion() + "\n";
        return res;
    }
}