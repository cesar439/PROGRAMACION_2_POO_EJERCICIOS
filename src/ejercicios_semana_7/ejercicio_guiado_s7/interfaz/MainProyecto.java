package ejercicios_semana_7.ejercicio_guiado_s7.interfaz;

import ejercicios_semana_7.ejercicio_guiado_s7.modelo.Desarrollador;
import ejercicios_semana_7.ejercicio_guiado_s7.gestion.Proyecto;

public class MainProyecto {
    public static void main(String[] args) {
        Desarrollador d1 = new Desarrollador("D01", "Ana", "Backend", 20);
        Desarrollador d2 = new Desarrollador("D02", "Luis", "Frontend", 15);
        Desarrollador d3 = new Desarrollador("D03", "Carla", "DevOps", 25);

        Proyecto proyecto = new Proyecto("Sistema de Ventas");
        proyecto.agregarDesarrollador(d1);
        proyecto.agregarDesarrollador(d2);
        proyecto.agregarDesarrollador(d3);

        System.out.println(proyecto.mostrarEquipo());
        System.out.println("Total horas: " + proyecto.calcularTotalHoras());
        System.out.println("Buscar D02: " + (proyecto.buscarDesarrollador("D02") != null ? "Encontrado" : "No"));
        System.out.println("Eliminar D02: " + proyecto.eliminarDesarrollador("D02"));
        System.out.println("Mayor carga: " + proyecto.obtenerMayorCarga().mostrarInformacion());
    }
}