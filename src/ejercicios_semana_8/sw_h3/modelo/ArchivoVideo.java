package ejercicios_semana_8.sw_h3.modelo;

public class ArchivoVideo extends Archivo {
    public ArchivoVideo(String nombre, double tamanoMB) { super(nombre, tamanoMB); }
    @Override public double calcularEspacioProcesado() { return getTamanoMB() * 0.5; }
    @Override public String mostrarInformacion() { return "[VID] " + super.mostrarInformacion() + " -> " + calcularEspacioProcesado() + " MB"; }
}