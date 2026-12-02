package ejercicios_semana_8.sw_h2.modelo;

public class NotificacionEmail extends Notificacion {
    private String asunto;
    public NotificacionEmail(String dest, String msg, String asunto) { super(dest, msg); this.asunto = asunto; }
    @Override public String generarMensaje() { return "[EMAIL] Asunto: " + asunto + " | " + super.generarMensaje(); }
}