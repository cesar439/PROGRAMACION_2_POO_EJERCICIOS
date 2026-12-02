package ejercicios_semana_9.s9_poo_1_sesion.modelo;

public class Sesion {
    private String ipConexion, horaInicio;
    private Usuario usuario;

    public Sesion(String ipConexion, String horaInicio, Usuario usuario) {
        this.ipConexion = ipConexion;
        this.horaInicio = horaInicio;
        this.usuario = usuario;
    }

    public String getIpConexion() { return ipConexion; }
    public String getHoraInicio() { return horaInicio; }
    public Usuario getUsuario() { return usuario; }
}