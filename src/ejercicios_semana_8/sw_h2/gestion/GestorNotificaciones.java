package ejercicios_semana_8.sw_h2.gestion;
import ejercicios_semana_8.sw_h2.modelo.*;
import java.util.ArrayList;

public class GestorNotificaciones {
    private ArrayList<Notificacion> lista = new ArrayList<>();
    public void agregar(Notificacion n) { lista.add(n); }
    public String listar() {
        String res = "";
        for (Notificacion n : lista) res += n.generarMensaje() + "\n";
        return res;
    }
}