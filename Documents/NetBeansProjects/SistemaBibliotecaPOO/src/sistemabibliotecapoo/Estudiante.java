
package sistemabibliotecapoo;

public class Estudiante extends Usuario {

    private String carrera;
    private int semestre;

    public Estudiante(String id, String cedula, String nombres,
            int edad, String direccionDomicilio,
            String carrera, int semestre) {

        super(id, cedula, nombres, edad, direccionDomicilio);

        this.carrera = carrera;
        this.semestre = semestre;
    }
}