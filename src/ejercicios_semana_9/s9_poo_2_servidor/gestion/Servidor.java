package ejercicios_semana_9.s9_poo_2_servidor.gestion;

import ejercicios_semana_9.s9_poo_2_servidor.modelo.Evento;

public class Servidor {
    private String nombreServidor;
    private Evento[] eventos;

    public Servidor(String nombreServidor, Evento[] eventos) {
        this.nombreServidor = nombreServidor;
        this.eventos = eventos;
    }

    public String mostrarEventos() {
        String res = "Servidor: " + nombreServidor + "\n";
        for (Evento e : eventos) {
            if (e != null) res += "- " + e.mostrarInfo() + "\n";
        }
        return res;
    }
}