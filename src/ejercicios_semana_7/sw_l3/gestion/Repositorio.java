package ejercicios_semana_7.sw_l3.gestion;
import ejercicios_semana_7.sw_l3.modelo.*;
import java.util.ArrayList;

public class Repositorio {
    private ArrayList<Commit> commits;

    public Repositorio() {
        this.commits = new ArrayList<>();
    }

    public boolean registrarCommit(String codigo, String autor, String descripcion) {
        if (buscarPorCodigo(codigo) != null) return false;
        commits.add(new Commit(codigo, autor, descripcion));
        return true;
    }

    public boolean eliminarUltimoCommit() {
        if (commits.isEmpty()) return false;
        commits.remove(commits.size() - 1);
        return true;
    }

    public Commit buscarPorCodigo(String codigo) {
        for (Commit c : commits) {
            if (c.getCodigo().equals(codigo)) return c;
        }
        return null;
    }

    public int contarPorAutor(String autor) {
        int count = 0;
        for (Commit c : commits) if (c.getAutor().equals(autor)) count++;
        return count;
    }

    public String mostrarHistorial() {
        String res = "";
        for (Commit c : commits) res += c.mostrarInformacion() + "\n";
        return res;
    }
}