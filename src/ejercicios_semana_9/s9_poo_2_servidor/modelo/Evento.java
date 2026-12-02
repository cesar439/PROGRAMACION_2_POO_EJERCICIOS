package ejercicios_semana_9.s9_poo_2_servidor.modelo;

public class Evento {
    private String descripcion, nivelRiesgo;

    public Evento(String descripcion, String nivelRiesgo) {
        this.descripcion = descripcion;
        this.nivelRiesgo = nivelRiesgo;
    }

    public String mostrarInfo() { return "[" + nivelRiesgo + "] " + descripcion; }
}