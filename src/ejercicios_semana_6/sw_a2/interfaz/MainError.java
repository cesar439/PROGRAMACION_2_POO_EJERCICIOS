package ejercicios_semana_6.sw_a2.interfaz;

import ejercicios_semana_6.sw_a2.modelo.AnalizadorErrores;
import ejercicios_semana_6.sw_a2.modelo.ErrorSoftware;

public class MainError {
    public static void main(String[] args) {
        ErrorSoftware[] errores = {
                new ErrorSoftware("E01", "Caída de servidor", "ALTA", true),
                new ErrorSoftware("E02", "Fallo en login", "ALTA", false),
                new ErrorSoftware("E03", "Botón desalineado", "BAJA", false),
                new ErrorSoftware("E04", "Lentitud en consulta", "MEDIA", false),
                new ErrorSoftware("E05", "Error de ortografía", "BAJA", true),
                new ErrorSoftware("E06", "Timeout en API", "MEDIA", true),
                new ErrorSoftware("E07", "Fuga de memoria", "ALTA", false)
        };

        AnalizadorErrores analizador = new AnalizadorErrores(errores);

        System.out.println("Pendientes: " + analizador.contarPendientes());
        System.out.println("Conteo ALTA: " + analizador.contarPorSeveridad("ALTA"));
        System.out.println("Lista ALTA:\n" + analizador.listarPorSeveridad("ALTA"));

        ErrorSoftware e1 = analizador.buscarPorCodigo("E04");
        System.out.println("Buscar E04: " + (e1 != null ? e1.mostrarInformacion() : "No existe"));

        ErrorSoftware e2 = analizador.buscarPorCodigo("E99");
        System.out.println("Buscar E99: " + (e2 != null ? e2.mostrarInformacion() : "No existe"));

        ErrorSoftware primeroAlta = analizador.obtenerPrimerPendienteAlta();
        System.out.println("Primer pendiente ALTA: " + (primeroAlta != null ? primeroAlta.mostrarInformacion() : "Ninguno"));
    }
}