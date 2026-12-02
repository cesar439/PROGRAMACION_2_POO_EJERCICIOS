package ejercicios_semana_9.s9_col_3_seguridad.modelo;

public class Phishing extends Amenaza {
    public Phishing(String nombre, int riesgo, String fecha) { super(nombre, riesgo, fecha); }
    @Override public String generarRecomendacion() { return "Bloquear remitente y restablecer credenciales"; }
    @Override public String getTipo() { return "Phishing"; }
}