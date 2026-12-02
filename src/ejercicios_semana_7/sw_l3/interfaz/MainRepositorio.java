package ejercicios_semana_7.sw_l3.interfaz;
import ejercicios_semana_7.sw_l3.gestion.Repositorio;
public class MainRepositorio {
    public static void main(String[] args) {
        Repositorio repo = new Repositorio();
        repo.registrarCommit("C01", "Cesar", "Init repo");
        repo.registrarCommit("C02", "Ana", "Add login");
        repo.registrarCommit("C03", "Cesar", "Fix bug");
        repo.registrarCommit("C04", "Luis", "Add UI");
        repo.registrarCommit("C05", "Cesar", "Refactor");
        repo.registrarCommit("C06", "Ana", "Docs");

        System.out.println("Commits de Cesar: " + repo.contarPorAutor("Cesar"));
        System.out.println("Eliminar último: " + repo.eliminarUltimoCommit());
        System.out.println(repo.mostrarHistorial());
    }
}