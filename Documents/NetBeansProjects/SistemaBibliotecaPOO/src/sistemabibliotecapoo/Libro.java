
package sistemabibliotecapoo;

public class Libro extends MaterialBiblioteca implements IPrestamo {

    private String genero;
    private int numeroPaginas;

    public Libro(String codigo, String titulo, String autor,
            int anioPublicacion, boolean disponible,
            String genero, int numeroPaginas) {

        super(codigo, titulo, autor, anioPublicacion, disponible);

        this.genero = genero;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 0.50;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("LIBRO");
        System.out.println("Codigo: " + getCodigo());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Autor: " + getAutor());
        System.out.println("Genero: " + genero);
        System.out.println("Paginas: " + numeroPaginas);
    }

    @Override
    public void prestar() {
        setDisponible(false);
        System.out.println("Libro prestado");
    }

    @Override
    public void devolver() {
        setDisponible(true);
        System.out.println("Libro devuelto");
    }
}
