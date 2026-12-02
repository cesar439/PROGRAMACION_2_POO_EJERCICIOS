package ejercicios_semana_9.s9_col_2_biometrico.modelo;

public class ReconocimientoFacial extends MetodoAutenticacion {
    public ReconocimientoFacial(int nivel) { super(nivel); }
    @Override public String autenticar() { return "Reconocimiento Facial (Nivel " + getNivelSeguridad() + ")"; }
}