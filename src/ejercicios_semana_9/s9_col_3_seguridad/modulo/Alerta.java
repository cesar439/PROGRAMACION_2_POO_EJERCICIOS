package ejercicios_semana_9.s9_col_3_seguridad.modelo;

public class Alerta {
    private String fechaHora, recomendacion;

    public Alerta(String fechaHora, String recomendacion) {
        this.fechaHora = fechaHora;
        this.recomendacion = recomendacion;
    }

    public String mostrarInfo() { return "[" + fechaHora + "] Acción: " + recomendacion; }
}