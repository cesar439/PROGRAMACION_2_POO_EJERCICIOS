package ejercicios_semana_8.sw_h1.modelo;

public class Disenador extends Empleado {
    public Disenador(String id, String nombre, double salario) { super(id, nombre, salario); }
    @Override public double calcularBono() { return getSalarioBase() * 0.12; }
    @Override public String mostrarInformacion() { return "Diseñador: " + super.mostrarInformacion() + " | Bono: $" + calcularBono(); }
}