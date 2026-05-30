
package sistemabibliotecapoo;

public class Prestamo {
    private Usuario usuario;
    private MaterialBiblioteca material;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private double multa;

    public Prestamo(Usuario usuario, MaterialBiblioteca material,
            String fechaPrestamo, String fechaDevolucion) {

        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public void calcularMulta(int dias) {

        multa = material.calcularMulta(dias);
    }

    public void mostrarPrestamo() {

        System.out.println("Usuario: " + usuario.getNombres());
        System.out.println("Material: " + material.getTitulo());
        System.out.println("Multa: $" + multa);
    }
}
