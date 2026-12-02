package ejercicios_semana_6.sw_a3.interfaz;

import ejercicios_semana_6.sw_a3.modelo.AnalizadorVersiones;
import ejercicios_semana_6.sw_a3.modelo.VersionSoftware;

public class MainVersion {
    public static void main(String[] args) {
        VersionSoftware[] versiones = {
                new VersionSoftware("1.0", "2026-01-10", true, 25),
                new VersionSoftware("1.1", "2026-02-15", false, 12),
                new VersionSoftware("1.2", "2026-03-20", true, 18),
                new VersionSoftware("2.0", "2026-05-01", true, 40),
                new VersionSoftware("2.1", "2026-06-12", false, 9)
        };

        AnalizadorVersiones analizador = new AnalizadorVersiones(versiones);

        System.out.println("Estables: " + analizador.contarEstables());
        System.out.println("Total cambios: " + analizador.sumarCambios());
        System.out.println("Promedio cambios: " + analizador.calcularPromedioCambios());

        VersionSoftware v1 = analizador.buscarVersion("2.0");
        System.out.println("Buscar 2.0: " + (v1 != null ? v1.mostrarInformacion() : "No existe"));

        VersionSoftware v2 = analizador.buscarVersion("3.0");
        System.out.println("Buscar 3.0: " + (v2 != null ? v2.mostrarInformacion() : "No existe"));

        VersionSoftware masCambios = analizador.obtenerVersionMasCambios();
        System.out.println("Más cambios: " + (masCambios != null ? masCambios.mostrarInformacion() : "Ninguna"));
    }
}