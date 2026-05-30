
package sistemabibliotecapoo;

public class Docente extends Usuario {

    private String departamento;
    private String especialidad;

    public Docente(String id, String cedula, String nombres,
            int edad, String direccionDomicilio,
            String departamento, String especialidad) {

        super(id, cedula, nombres, edad, direccionDomicilio);

        this.departamento = departamento;
        this.especialidad = especialidad;
    }
}