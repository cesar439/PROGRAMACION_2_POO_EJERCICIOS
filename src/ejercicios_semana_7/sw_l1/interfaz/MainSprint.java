package ejercicios_semana_7.sw_l1.interfaz;
import ejercicios_semana_7.sw_l1.gestion.*;
public class MainSprint {
    public static void main(String[] args) {
        Sprint sprint = new Sprint();
        sprint.crearTarea("T1", "Login", 5);
        sprint.crearTarea("T2", "Registro", 4);
        sprint.crearTarea("T3", "Dashboard", 8);
        sprint.crearTarea("T4", "API REST", 10);
        sprint.crearTarea("T5", "Testing", 6);

        sprint.completarTarea("T1");
        sprint.completarTarea("T2");

        System.out.println(sprint.mostrarTareas());
        System.out.println("Completadas: " + sprint.contarCompletadas());
        System.out.println("Horas pendientes: " + sprint.calcularHorasPendientes());
    }
}