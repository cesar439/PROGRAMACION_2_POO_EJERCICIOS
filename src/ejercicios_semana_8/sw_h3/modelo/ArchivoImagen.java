package ejercicios_semana_8.sw_h3.modelo;

public class ArchivoImagen extends Archivo {
    public ArchivoImagen(String nombre, double tamanoMB) { super(nombre, tamanoMB); }
    @Override public double calcularEspacioProcesado() { return getTamanoMB() * 0.6; }
    @Override public String mostrarInformacion() { return "[IMG] " + super.mostrarInformacion() + " -> " + calcularEspacioProcesado() + " MB"; }
}