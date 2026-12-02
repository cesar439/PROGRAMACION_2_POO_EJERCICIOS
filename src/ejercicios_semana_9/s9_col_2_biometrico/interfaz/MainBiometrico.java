package ejercicios_semana_9.s9_col_2_biometrico.interfaz;

import ejercicios_semana_9.s9_col_2_biometrico.gestion.GestorAcceso;
import ejercicios_semana_9.s9_col_2_biometrico.modelo.*;

public class MainBiometrico {
    public static void main(String[] args) {
        Empleado e1 = new Empleado("Cesar");
        e1.agregarMetodo(new HuellaDigital(7));
        e1.agregarMetodo(new TokenSeguridad(10));

        GestorAcceso gestor = new GestorAcceso();
        gestor.agregarEmpleado(e1);
        System.out.println(gestor.mostrarReporte(8));
    }
}