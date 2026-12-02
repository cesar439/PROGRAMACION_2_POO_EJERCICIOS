package ejercicios_semana_8.sw_h3.modelo;

public class ArchivoTexto extends Archivo {
    public ArchivoTexto(String nombre, double tamanoMB) { super(nombre, tamanoMB); }
    @Override public double calcularEspacioProcesado() { return getTamanoMB() * 0.8; }
    @Override public String mostrarInformacion() { return "[TXT] " + super.mostrarInformacion() + " -> " + calcularEspacioProcesado() + " MB"; }
}