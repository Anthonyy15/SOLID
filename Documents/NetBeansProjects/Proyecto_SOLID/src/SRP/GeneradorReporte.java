package SRP;

public class GeneradorReporte {

    public void generar(Empleado empleado) {

        System.out.println("====== REPORTE ======");
        System.out.println("Empleado: " + empleado.getNombre());
        System.out.println("Salario: $" + empleado.getSalario());

    }

}