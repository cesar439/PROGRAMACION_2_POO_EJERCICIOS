package ejercicios_semana_7.sw_l2.interfaz;
import ejercicios_semana_7.sw_l2.gestion.*;
import ejercicios_semana_7.sw_l2.modelo.*;
public class MainEmpresa {
    public static void main(String[] args) {
        Proyecto p1 = new Proyecto("P01", "ERP", 15000);
        Proyecto p2 = new Proyecto("P02", "App Móvil", 8500);
        Proyecto p3 = new Proyecto("P03", "E-Commerce", 12000);
        Proyecto p4 = new Proyecto("P04", "CRM", 9500);

        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarProyecto(p1);
        empresa.agregarProyecto(p2);
        empresa.agregarProyecto(p3);
        empresa.agregarProyecto(p4);

        System.out.println(empresa.mostrarProyectos());
        System.out.println("Presupuesto total: $" + empresa.calcularPresupuestoTotal());
        System.out.println("Mayor presupuesto: " + empresa.obtenerMayorPresupuesto().mostrarInformacion());
        System.out.println("Eliminar P02: " + empresa.eliminarProyecto("P02"));
    }
}