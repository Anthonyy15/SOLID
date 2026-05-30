
package sistemabibliotecapoo;

public class Usuario {
     private String id;
    private String cedula;
    private String nombres;
    private int edad;
    private String direccionDomicilio;

    public Usuario(String id, String cedula, String nombres,
            int edad, String direccionDomicilio) {

        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;

        if (edad > 0) {
            this.edad = edad;
        } else {
            this.edad = 18;
        }

        this.direccionDomicilio = direccionDomicilio;
    }

    public String getNombres() {
        return nombres;
    }

    public void mostrarDatos() {

        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombres);
        System.out.println("Cedula: " + cedula);
    }
}
