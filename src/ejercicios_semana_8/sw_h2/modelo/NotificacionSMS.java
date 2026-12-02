package ejercicios_semana_8.sw_h2.modelo;

public class NotificacionSMS extends Notificacion {
    public NotificacionSMS(String dest, String msg) { super(dest, msg); }
    @Override public String generarMensaje() { return "[SMS] " + super.generarMensaje(); }
}