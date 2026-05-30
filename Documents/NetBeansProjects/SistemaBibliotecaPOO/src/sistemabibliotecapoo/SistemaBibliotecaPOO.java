
package sistemabibliotecapoo;
import java.util.Scanner;

public class SistemaBibliotecaPOO {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA BIBLIOTECA =====");
            System.out.println("1. Agregar Estudiante");
            System.out.println("2. Agregar Docente");
            System.out.println("3. Agregar Libro");
            System.out.println("4. Agregar Revista");
            System.out.println("5. Agregar Tesis");
            System.out.println("6. Mostrar Usuarios");
            System.out.println("7. Mostrar Materiales");
            System.out.println("8. Realizar Prestamo");
            System.out.println("9. Mostrar Prestamos");
            System.out.println("10. Salir");

            System.out.print("Ingrese opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\n--- ESTUDIANTE ---");

                    System.out.print("ID: ");
                    String idE = sc.nextLine();

                    System.out.print("Cedula: ");
                    String cedulaE = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreE = sc.nextLine();

                    System.out.print("Edad: ");
                    int edadE = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Direccion: ");
                    String direccionE = sc.nextLine();

                    System.out.print("Carrera: ");
                    String carrera = sc.nextLine();

                    System.out.print("Semestre: ");
                    int semestre = sc.nextInt();
                    sc.nextLine();

                    Estudiante est = new Estudiante(
                            idE,
                            cedulaE,
                            nombreE,
                            edadE,
                            direccionE,
                            carrera,
                            semestre
                    );

                    biblioteca.agregarUsuario(est);

                    System.out.println("Estudiante agregado");

                    break;

                case 2:

                    System.out.println("\n--- DOCENTE ---");

                    System.out.print("ID: ");
                    String idD = sc.nextLine();

                    System.out.print("Cedula: ");
                    String cedulaD = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreD = sc.nextLine();

                    System.out.print("Edad: ");
                    int edadD = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Direccion: ");
                    String direccionD = sc.nextLine();

                    System.out.print("Departamento: ");
                    String departamento = sc.nextLine();

                    System.out.print("Especialidad: ");
                    String especialidad = sc.nextLine();

                    Docente doc = new Docente(
                            idD,
                            cedulaD,
                            nombreD,
                            edadD,
                            direccionD,
                            departamento,
                            especialidad
                    );

                    biblioteca.agregarUsuario(doc);

                    System.out.println("Docente agregado");

                    break;

                case 3:

                    System.out.println("\n--- LIBRO ---");

                    System.out.print("Codigo: ");
                    String codigoL = sc.nextLine();

                    System.out.print("Titulo: ");
                    String tituloL = sc.nextLine();

                    System.out.print("Autor: ");
                    String autorL = sc.nextLine();

                    System.out.print("Año: ");
                    int anioL = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Genero: ");
                    String genero = sc.nextLine();

                    System.out.print("Paginas: ");
                    int paginas = sc.nextInt();
                    sc.nextLine();

                    Libro libro = new Libro(
                            codigoL,
                            tituloL,
                            autorL,
                            anioL,
                            true,
                            genero,
                            paginas
                    );

                    biblioteca.agregarMaterial(libro);

                    System.out.println("Libro agregado");

                    break;

                case 4:

                    System.out.println("\n--- REVISTA ---");

                    System.out.print("Codigo: ");
                    String codigoR = sc.nextLine();

                    System.out.print("Titulo: ");
                    String tituloR = sc.nextLine();

                    System.out.print("Autor: ");
                    String autorR = sc.nextLine();

                    System.out.print("Año: ");
                    int anioR = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Numero edicion: ");
                    int edicion = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    Revista revista = new Revista(
                            codigoR,
                            tituloR,
                            autorR,
                            anioR,
                            true,
                            edicion,
                            categoria
                    );

                    biblioteca.agregarMaterial(revista);

                    System.out.println("Revista agregada");

                    break;

                case 5:

                    System.out.println("\n--- TESIS ---");

                    System.out.print("Codigo: ");
                    String codigoT = sc.nextLine();

                    System.out.print("Titulo: ");
                    String tituloT = sc.nextLine();

                    System.out.print("Autor: ");
                    String autorT = sc.nextLine();

                    System.out.print("Año: ");
                    int anioT = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Tema: ");
                    String tema = sc.nextLine();

                    System.out.print("Departamento: ");
                    String depa = sc.nextLine();

                    Tesis tesis = new Tesis(
                            codigoT,
                            tituloT,
                            autorT,
                            anioT,
                            true,
                            tema,
                            depa
                    );

                    biblioteca.agregarMaterial(tesis);

                    System.out.println("Tesis agregada");

                    break;

                case 6:

                    biblioteca.mostrarUsuarios();

                    break;

                case 7:

                    biblioteca.mostrarMateriales();

                    break;

                case 8:

                    biblioteca.realizarPrestamo();

                    break;

                case 9:

                    biblioteca.mostrarPrestamos();

                    break;

                case 10:

                    System.out.println("Saliendo...");

                    break;

                default:

                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 10);

    }
}
