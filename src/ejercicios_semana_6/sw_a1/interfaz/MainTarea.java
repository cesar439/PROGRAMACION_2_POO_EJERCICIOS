package ejercicios_semana_6.sw_a1.interfaz;

import ejercicios_semana_6.sw_a1.modelo.AnalizadorTareas;
import ejercicios_semana_6.sw_a1.modelo.Tarea;

public class MainTarea {
    public static void main(String[] args) {
        Tarea[] tareas = {
                new Tarea("T01", "Diseño BD", 6.5, true),
                new Tarea("T02", "API Login", 8.0, true),
                new Tarea("T03", "Vista Home", 5.0, false),
                new Tarea("T04", "Pruebas Unitarias", 4.5, false),
                new Tarea("T05", "Integración Pagos", 12.0, false),
                new Tarea("T06", "Despliegue", 3.0, true)
        };

        AnalizadorTareas analizador = new AnalizadorTareas(tareas);

        System.out.println("Completadas: " + analizador.contarCompletadas());
        System.out.println("Horas totales: " + analizador.calcularHorasTotales());
        System.out.println("Porcentaje completadas: " + analizador.calcularPorcentajeCompletadas() + "%");

        Tarea t1 = analizador.buscarPorCodigo("T02");
        System.out.println("Buscar T02: " + (t1 != null ? t1.mostrarInformacion() : "No existe"));

        Tarea t2 = analizador.buscarPorCodigo("T99");
        System.out.println("Buscar T99: " + (t2 != null ? t2.mostrarInformacion() : "No existe"));

        Tarea mayor = analizador.obtenerTareaMayorDuracion();
        System.out.println("Mayor duración: " + (mayor != null ? mayor.mostrarInformacion() : "Ninguna"));
    }
}