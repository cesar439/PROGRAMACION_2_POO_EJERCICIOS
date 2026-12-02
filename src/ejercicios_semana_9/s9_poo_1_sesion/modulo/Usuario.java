package ejercicios_semana_9.s9_poo_1_sesion.modelo;

public class Usuario {
    private String nombreUsuario, rol, correo;

    public Usuario(String nombreUsuario, String rol, String correo) {
        this.nombreUsuario = nombreUsuario;
        this.rol = rol;
        this.correo = correo;
    }

    public String mostrarInfo() { return nombreUsuario + " [" + rol + "] (" + correo + ")"; }
}