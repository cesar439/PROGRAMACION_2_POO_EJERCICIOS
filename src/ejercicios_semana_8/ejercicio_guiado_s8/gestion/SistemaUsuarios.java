package ejercicios_semana_8.ejercicio_guiado_s8.gestion;
import ejercicios_semana_8.ejercicio_guiado_s8.modelo.*;
import java.util.ArrayList;

public class SistemaUsuarios {
    private ArrayList<Usuario> usuarios;

    public SistemaUsuarios() { this.usuarios = new ArrayList<>(); }

    public void agregarUsuario(Usuario u) { usuarios.add(u); }

    public Usuario buscarUsuario(String username) {
        for (Usuario u : usuarios) if (u.getUsername().equals(username)) return u;
        return null;
    }

    public boolean eliminarUsuario(String username) {
        Usuario u = buscarUsuario(username);
        return u != null && usuarios.remove(u);
    }

    public String mostrarUsuarios() {
        String res = "";
        for (Usuario u : usuarios) res += u.mostrarInformacion() + "\n";
        return res;
    }
}