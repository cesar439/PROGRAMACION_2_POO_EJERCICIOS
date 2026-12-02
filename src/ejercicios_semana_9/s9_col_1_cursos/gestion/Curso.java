package ejercicios_semana_9.s9_col_1_cursos.gestion;

import ejercicios_semana_9.s9_col_1_cursos.modelo.Unidad;
import java.util.ArrayList;

public class Curso {
    private String nombre;
    private ArrayList<Unidad> unidades;

    public Curso(String nombre) {
        this.nombre = nombre;
        this.unidades = new ArrayList<>();
        this.unidades.add(new Unidad("Unidad 1: Fundamentos", 10));
        this.unidades.add(new Unidad("Unidad 2: POO y Relaciones", 14));
        this.unidades.add(new Unidad("Unidad 3: Colecciones", 12));
    }

    public String mostrarCurso() {
        String res = "Curso: " + nombre + "\n";
        for (Unidad u : unidades) res += "- " + u.mostrarInfo() + "\n";
        return res;
    }
}