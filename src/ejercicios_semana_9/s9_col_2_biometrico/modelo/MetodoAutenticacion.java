package ejercicios_semana_9.s9_col_2_biometrico.modelo;

public abstract class MetodoAutenticacion {
    private int nivelSeguridad;
    public MetodoAutenticacion(int nivelSeguridad) { this.nivelSeguridad = nivelSeguridad; }
    public int getNivelSeguridad() { return nivelSeguridad; }
    public abstract String autenticar();
}