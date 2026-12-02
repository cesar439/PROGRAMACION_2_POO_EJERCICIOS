package ejercicios_semana_8.sw_h2.modelo;

public class NotificacionPush extends Notificacion {
    private String app;
    public NotificacionPush(String dest, String msg, String app) { super(dest, msg); this.app = app; }
    @Override public String generarMensaje() { return "[PUSH - " + app + "] " + super.generarMensaje(); }
}