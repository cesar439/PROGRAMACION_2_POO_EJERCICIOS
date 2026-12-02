package ejercicios_semana_8.sw_h1.modelo;

public class Tester extends Empleado {
    public Tester(String id, String nombre, double salario) { super(id, nombre, salario); }
    @Override public double calcularBono() { return getSalarioBase() * 0.10; }
    @Override public String mostrarInformacion() { return "Tester: " + super.mostrarInformacion() + " | Bono: $" + calcularBono(); }
}