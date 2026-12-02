package ejercicios_semana_9.s9_col_3_seguridad.modelo;

public abstract class Amenaza {
    private String nombre;
    private int nivelRiesgo;
    private Alerta alerta;

    public Amenaza(String nombre, int nivelRiesgo, String fechaHora) {
        this.nombre = nombre;
        this.nivelRiesgo = nivelRiesgo;
        this.alerta = new Alerta(fechaHora, generarRecomendacion());
    }

    public abstract String generarRecomendacion();
    public abstract String getTipo();

    public String mostrarInfo() {
        return getTipo() + " - " + nombre + " (Riesgo " + nivelRiesgo + ") | " + alerta.mostrarInfo();
    }
}