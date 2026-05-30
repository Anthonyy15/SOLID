
package sistemabibliotecapoo;


  public class Revista extends MaterialBiblioteca implements IPrestamo {

    private int numeroEdicion;
    private String categoria;

    public Revista(String codigo, String titulo, String autor,
            int anioPublicacion, boolean disponible,
            int numeroEdicion, String categoria) {

        super(codigo, titulo, autor, anioPublicacion, disponible);

        this.numeroEdicion = numeroEdicion;
        this.categoria = categoria;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.0;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("REVISTA");
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Categoria: " + categoria);
        System.out.println("Edicion: " + numeroEdicion);
    }

    @Override
    public void prestar() {
        setDisponible(false);
        System.out.println("Revista prestada");
    }

    @Override
    public void devolver() {
        setDisponible(true);
        System.out.println("Revista devuelta");
    }
    }
  

