package ejercicios_semana_8.sw_h3.interfaz;
import ejercicios_semana_8.sw_h3.gestion.*;
import ejercicios_semana_8.sw_h3.modelo.*;
import ejercicios_semana_8.sw_h3.gestion.RepositorioArchivos;
import ejercicios_semana_8.sw_h3.modelo.ArchivoImagen;
import ejercicios_semana_8.sw_h3.modelo.ArchivoTexto;
import ejercicios_semana_8.sw_h3.modelo.ArchivoVideo;

public class MainArchivos {
    public static void main(String[] args) {
        RepositorioArchivos repo = new RepositorioArchivos();
        repo.agregar(new ArchivoTexto("notas.txt", 2));
        repo.agregar(new ArchivoImagen("foto.png", 10));
        repo.agregar(new ArchivoVideo("demo.mp4", 100));

        System.out.println(repo.listar());
        System.out.println("Espacio procesado total: " + repo.sumarEspacioProcesado() + " MB");
    }
}