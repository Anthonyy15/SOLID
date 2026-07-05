package principal;

import DIP.Cliente;
import DIP.Email;
import DIP.Notificacion;
import ISP.Multifuncional;
import LSP.Ave;
import LSP.Pato;
import LSP.Pinguino;
import OCP.Descuento;
import OCP.DescuentoCliente;
import OCP.DescuentoEstudiante;
import SRP.Empleado;
import SRP.GeneradorReporte;
import java.util.Scanner;

import srp.*;
import ocp.*;
import lsp.*;
import isp.*;
import dip.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {

            System.out.println("\n========== PRINCIPIOS SOLID ==========");
            System.out.println("1. SRP - Responsabilidad Unica");
            System.out.println("2. OCP - Abierto/Cerrado");
            System.out.println("3. LSP - Sustitucion de Liskov");
            System.out.println("4. ISP - Segregacion de Interfaces");
            System.out.println("5. DIP - Inversion de Dependencias");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:

                    System.out.print("Ingrese el nombre del empleado: ");
                    sc.nextLine();
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese el salario: ");
                    double salario = sc.nextDouble();

                    Empleado empleado = new Empleado(nombre, salario);
                    GeneradorReporte reporte = new GeneradorReporte();

                    reporte.generar(empleado);

                    break;

                case 2:

                    System.out.print("Ingrese el precio del producto: ");
                    double precio = sc.nextDouble();

                    System.out.println("1. Descuento Estudiante");
                    System.out.println("2. Descuento Cliente");
                    System.out.print("Seleccione: ");

                    int tipo = sc.nextInt();

                    Descuento descuento;

                    if (tipo == 1) {
                    descuento = new DescuentoEstudiante();
                         } else {
                    descuento = new DescuentoCliente();
                    }

                    System.out.println("Precio final: $" + descuento.calcular(precio));

                    break;


                case 3:

                    Ave pato = new Pato();
                    Ave pinguino = new Pinguino();

                    pato.moverse();
                    pinguino.moverse();

                    break;

                case 4:

                    Multifuncional multi = new Multifuncional();

                    multi.imprimir();
                    multi.escanear();

                    break;

                case 5:

                    Notificacion email = new Email();

                    Cliente cliente = new Cliente(email);

                    cliente.comprar();

                    break;

                case 6:

                    System.out.println("Programa finalizado.");

                    break;

                default:

                    System.out.println("Opción incorrecta.");

            }

        } while (opcion != 6);

        sc.close();

    }

}