package ejercicios_semana_6.ejercicio_guiado_s6.interfaz;

import ejercicios_semana_6.ejercicio_guiado_s6.modelo.AnalizadorProyecto;
import ejercicios_semana_6.ejercicio_guiado_s6.modelo.Modulo;

public class MainProyecto {
    public static void main(String[] args) {
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticación", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Reportes", "Python", 100, true);
        modulos[3] = new Modulo("Pagos", "Java", 40, false);
        modulos[4] = new Modulo("Notificaciones", "JavaScript", 60, false);

        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        System.out.println(analizador.listarModulos());
        System.out.println("Terminados: " + analizador.contarTerminados());
        System.out.println("Promedio progreso: " + analizador.calcularProgresoPromedio() + "%");

        Modulo encontrado = analizador.buscarModulo("Autenticación");
        System.out.println("Búsqueda Autenticación: " + (encontrado != null ? encontrado.mostrarInformacion() : "No encontrado"));

        Modulo noEncontrado = analizador.buscarModulo("Seguridad");
        System.out.println("Búsqueda Seguridad: " + (noEncontrado != null ? noEncontrado.mostrarInformacion() : "No encontrado"));

        Modulo menor = analizador.obtenerMenorProgreso();
        System.out.println("Menor progreso: " + (menor != null ? menor.mostrarInformacion() : "Ninguno"));
    }
}