package ejercicios_semana_9.s9_poo_3_firewall.modelo;

public class Regla {
    private String protocolo, accion;

    public Regla(String protocolo, String accion) {
        this.protocolo = protocolo;
        this.accion = accion;
    }

    public String mostrarInfo() { return "Protocolo: " + protocolo + " | Acción: " + accion; }
}