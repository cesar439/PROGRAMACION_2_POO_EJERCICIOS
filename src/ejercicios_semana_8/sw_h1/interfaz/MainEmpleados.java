package ejercicios_semana_8.sw_h1.interfaz;
import ejercicios_semana_8.sw_h1.gestion.*;
import ejercicios_semana_8.sw_h1.modelo.*;
public class MainEmpleados {
    public static void main(String[] args) {
        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarEmpleado(new Programador("E1", "Cesar", 2000));
        empresa.agregarEmpleado(new Tester("E2", "Ana", 1500));
        empresa.agregarEmpleado(new Disenador("E3", "Luis", 1600));

        System.out.println(empresa.mostrarEmpleados());
        System.out.println("Total bonos: $" + empresa.calcularTotalBonos());
    }
}