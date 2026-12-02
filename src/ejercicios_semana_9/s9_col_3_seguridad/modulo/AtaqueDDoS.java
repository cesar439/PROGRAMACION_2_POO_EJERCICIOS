package ejercicios_semana_9.s9_col_3_seguridad.modelo;

public class AtaqueDDoS extends Amenaza {
    public AtaqueDDoS(String nombre, int riesgo, String fecha) { super(nombre, riesgo, fecha); }
    @Override public String generarRecomendacion() { return "Activar mitigación y limitar tráfico IP"; }
    @Override public String getTipo() { return "AtaqueDDoS"; }
}