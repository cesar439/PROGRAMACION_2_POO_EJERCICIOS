package ejercicios_semana_9.s9_poo_3_firewall.interfaz;

import ejercicios_semana_9.s9_poo_3_firewall.gestion.Firewall;

public class MainFirewall {
    public static void main(String[] args) {
        Firewall fw = new Firewall("FW-PERIMETRO", "TCP/443", "PERMITIR");
        System.out.println(fw.mostrarConfiguracion());
    }
}