package ejercicios_semana_9.s9_poo_3_firewall.gestion;

import ejercicios_semana_9.s9_poo_3_firewall.modelo.Regla;

public class Firewall {
    private String nombreFirewall;
    private Regla regla;

    public Firewall(String nombreFirewall, String protocolo, String accion) {
        this.nombreFirewall = nombreFirewall;
        this.regla = new Regla(protocolo, accion);
    }

    public String mostrarConfiguracion() {
        return "Firewall: " + nombreFirewall + " | " + regla.mostrarInfo();
    }
}