package ejercicios_semana_8.ejercicio_guiado_s8.modelo;

public class Usuario {
    private String username;
    private String correo;

    public Usuario(String username, String correo) {
        this.username = username;
        this.correo = correo;
    }

    public String getUsername() { return username; }
    public String obtenerPermisos() { return "Permisos básicos"; }
    public String mostrarInformacion() { return username + " (" + correo + ")"; }
}