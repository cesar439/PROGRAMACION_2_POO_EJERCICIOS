package ejercicios_semana_9.s9_poo_1_sesion.interfaz;

import ejercicios_semana_9.s9_poo_1_sesion.gestion.GestorSesiones;
import ejercicios_semana_9.s9_poo_1_sesion.modelo.*;

public class MainSesion {
    public static void main(String[] args) {
        Usuario u = new Usuario("cyunga", "Admin", "cyunga@udla.edu.ec");
        Sesion s = new Sesion("192.168.1.15", "09:30", u);
        GestorSesiones gestor = new GestorSesiones();
        System.out.println(gestor.mostrarDetalle(s));
    }
}