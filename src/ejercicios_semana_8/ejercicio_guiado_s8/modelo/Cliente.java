package ejercicios_semana_8.ejercicio_guiado_s8.modelo;

public class Cliente extends Usuario {
    private String plan;

    public Cliente(String username, String correo, String plan) {
        super(username, correo);
        this.plan = plan;
    }

    @Override
    public String obtenerPermisos() { return "Solo lectura (Plan " + plan + ")"; }

    @Override
    public String mostrarInformacion() { return "Cliente: " + super.mostrarInformacion() + " | " + obtenerPermisos(); }
}