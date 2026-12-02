package ejercicios_semana_9.s9_col_1_cursos.interfaz;

import ejercicios_semana_9.s9_col_1_cursos.gestion.Curso;

public class MainCurso {
    public static void main(String[] args) {
        Curso c = new Curso("Programación II");
        System.out.println(c.mostrarCurso());
    }
}