package ejercicios_semana_8.sw_h1.modelo;

public class Empleado {
    private String identificacion;
    private String nombre;
    private double salarioBase;

    public Empleado(String identificacion, String nombre, double salarioBase) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase() { return salarioBase; }
    public double calcularBono() { return salarioBase * 0.05; }
    public String mostrarInformacion() { return identificacion + " - " + nombre + " | Salario: $" + salarioBase; }
}