package ejercicios_semana_6.sw_a3.modelo;

public class AnalizadorVersiones {
    private VersionSoftware[] versiones;

    public AnalizadorVersiones(VersionSoftware[] versiones) {
        this.versiones = versiones;
    }

    public int contarEstables() {
        int c = 0;
        for (VersionSoftware v : versiones) {
            if (v != null && v.isEstable()) {
                c++;
            }
        }
        return c;
    }

    public VersionSoftware buscarVersion(String numero) {
        for (VersionSoftware v : versiones) {
            if (v != null && v.getNumero().equals(numero)) {
                return v;
            }
        }
        return null;
    }

    public VersionSoftware obtenerVersionMasCambios() {
        VersionSoftware mayor = null;
        for (VersionSoftware v : versiones) {
            if (v != null) {
                if (mayor == null || v.getCantidadCambios() > mayor.getCantidadCambios()) {
                    mayor = v;
                }
            }
        }
        return mayor;
    }

    public int sumarCambios() {
        int total = 0;
        for (VersionSoftware v : versiones) {
            if (v != null) {
                total += v.getCantidadCambios();
            }
        }
        return total;
    }

    public double calcularPromedioCambios() {
        int validas = 0;
        for (VersionSoftware v : versiones) {
            if (v != null) validas++;
        }
        return validas == 0 ? 0.0 : (double) sumarCambios() / validas;
    }
}