package ejercicios_semana_9.s9_col_1_cursos.modelo;

public class Unidad {
    private String titulo;
    private int horas;

    public Unidad(String titulo, int horas) {
        this.titulo = titulo;
        this.horas = horas;
    }

    public String mostrarInfo() { return titulo + " (" + horas + "h)"; }
}