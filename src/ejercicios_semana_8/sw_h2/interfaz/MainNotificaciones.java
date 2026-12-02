package ejercicios_semana_8.sw_h2.interfaz;
import ejercicios_semana_8.sw_h2.gestion.*;
import ejercicios_semana_8.sw_h2.modelo.*;
public class MainNotificaciones {
    public static void main(String[] args) {
        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregar(new NotificacionEmail("user@mail.com", "Bienvenido", "Registro"));
        gestor.agregar(new NotificacionSMS("+593999999", "Código: 4521"));
        gestor.agregar(new NotificacionPush("Cesar", "Nueva alerta", "AppSeguridad"));
        System.out.println(gestor.listar());
    }
}