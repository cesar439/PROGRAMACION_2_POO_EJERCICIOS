package ejercicios_semana_8.ejercicio_guiado_s8;

public class MainUsuarios {
    public static void main(String[] args) {
        SistemaUsuarios sistema = new SistemaUsuarios();
        sistema.agregarUsuario(new Administrador("admin1", "admin@demo.com", 1));
        sistema.agregarUsuario(new Desarrollador("dev1", "dev@demo.com", "Java"));
        sistema.agregarUsuario(new Cliente("cli1", "cli@demo.com", "Pro"));

        System.out.println(sistema.mostrarUsuarios());
        System.out.println("Eliminar cli1: " + sistema.eliminarUsuario("cli1"));
    }
}