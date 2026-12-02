package ejercicios_semana_9.s9_col_3_seguridad.interfaz;

import ejercicios_semana_9.s9_col_3_seguridad.gestion.AnalistaSeguridad;
import ejercicios_semana_9.s9_col_3_seguridad.modelo.*;

public class MainSeguridad {
    public static void main(String[] args) {
        AnalistaSeguridad analista = new AnalistaSeguridad("Cesar");
        analista.registrarAmenaza(new Malware("Trojan.Win32", 9, "2026-12-02 09:00"));
        analista.registrarAmenaza(new Phishing("Correo Banco Falso", 7, "2026-12-02 09:15"));
        analista.registrarAmenaza(new AtaqueDDoS("SYN Flood", 10, "2026-12-02 09:30"));

        System.out.println(analista.mostrarReporte());
        System.out.println("¿Existe Phishing?: " + analista.existeTipo("Phishing"));
    }
}