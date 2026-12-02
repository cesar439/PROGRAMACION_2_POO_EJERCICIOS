package ejercicios_semana_8.ejercicio_guiado_s8.modelo;

public class Administrador extends Usuario {
    private int nivel;

    public Administrador(String username, String correo, int nivel) {
        super(username, correo);
        this.nivel = nivel;
    }

    @Override
    public String obtenerPermisos() { return "Control total (Nivel " + nivel + ")"; }

    @Override
    public String mostrarInformacion() { return "Admin: " + super.mostrarInformacion() + " | " + obtenerPermisos(); }
}