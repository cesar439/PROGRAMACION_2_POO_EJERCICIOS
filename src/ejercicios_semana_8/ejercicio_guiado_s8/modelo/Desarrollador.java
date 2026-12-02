package ejercicios_semana_8.ejercicio_guiado_s8.modelo;

public class Desarrollador extends Usuario {
    private String lenguaje;

    public Desarrollador(String username, String correo, String lenguaje) {
        super(username, correo);
        this.lenguaje = lenguaje;
    }

    @Override
    public String obtenerPermisos() { return "Acceso a repositorios (" + lenguaje + ")"; }

    @Override
    public String mostrarInformacion() { return "Dev: " + super.mostrarInformacion() + " | " + obtenerPermisos(); }
}