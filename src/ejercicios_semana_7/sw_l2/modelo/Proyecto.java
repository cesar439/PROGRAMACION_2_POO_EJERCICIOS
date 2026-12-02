package ejercicios_semana_7.sw_l2.modelo;

public class Proyecto {
    private String codigo;
    private String nombre;
    private double presupuesto;

    public Proyecto(String codigo, String nombre, double presupuesto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.presupuesto = presupuesto;
    }

    public String getCodigo() { return codigo; }
    public double getPresupuesto() { return presupuesto; }

    public String mostrarInformacion() {
        return codigo + " - " + nombre + " | $" + presupuesto;
    }
}