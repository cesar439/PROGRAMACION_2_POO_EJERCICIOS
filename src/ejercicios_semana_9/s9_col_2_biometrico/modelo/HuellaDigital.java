package ejercicios_semana_9.s9_col_2_biometrico.modelo;

public class HuellaDigital extends MetodoAutenticacion {
    public HuellaDigital(int nivel) { super(nivel); }
    @Override public String autenticar() { return "Huella Digital (Nivel " + getNivelSeguridad() + ")"; }
}