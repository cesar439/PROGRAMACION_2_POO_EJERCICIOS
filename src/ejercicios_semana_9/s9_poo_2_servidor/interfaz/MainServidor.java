package ejercicios_semana_9.s9_poo_2_servidor.interfaz;

import ejercicios_semana_9.s9_poo_2_servidor.gestion.Servidor;
import ejercicios_semana_9.s9_poo_2_servidor.modelo.Evento;

public class MainServidor {
    public static void main(String[] args) {
        Evento[] logs = {
                new Evento("Intento SSH fallido", "ALTO"),
                new Evento("Backup completado", "BAJO")
        };
        Servidor srv = new Servidor("SRV-PROD-01", logs);
        System.out.println(srv.mostrarEventos());
    }
}