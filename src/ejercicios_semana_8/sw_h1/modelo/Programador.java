package ejercicios_semana_8.sw_h1.modelo;

public class Programador extends Empleado {
    public Programador(String id, String nombre, double salario) { super(id, nombre, salario); }
    @Override public double calcularBono() { return getSalarioBase() * 0.15; }
    @Override public String mostrarInformacion() { return "Programador: " + super.mostrarInformacion() + " | Bono: $" + calcularBono(); }
}