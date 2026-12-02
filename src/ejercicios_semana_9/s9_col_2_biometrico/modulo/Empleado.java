package ejercicios_semana_9.s9_col_2_biometrico.modelo;

import java.util.ArrayList;

public class Empleado {
    private String nombre;
    private ArrayList<MetodoAutenticacion> metodos = new ArrayList<>();

    public Empleado(String nombre) { this.nombre = nombre; }
    public String getNombre() { return nombre; }
    public void agregarMetodo(MetodoAutenticacion m) { metodos.add(m); }

    public boolean superaUmbral(int umbral) {
        for (MetodoAutenticacion m : metodos) if (m.getNivelSeguridad() > umbral) return true;
        return false;
    }

    public String mostrarMetodos() {
        String res = "Empleado: " + nombre + "\n";
        for (MetodoAutenticacion m : metodos) res += "- " + m.autenticar() + "\n";
        return res;
    }
}