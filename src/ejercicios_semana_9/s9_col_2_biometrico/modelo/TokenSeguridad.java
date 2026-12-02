package ejercicios_semana_9.s9_col_2_biometrico.modelo;

public class TokenSeguridad extends MetodoAutenticacion {
    public TokenSeguridad(int nivel) { super(nivel); }
    @Override public String autenticar() { return "Token Seguridad (Nivel " + getNivelSeguridad() + ")"; }
}