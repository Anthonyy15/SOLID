
package sistemabibliotecapoo;

public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean disponible;

    public MaterialBiblioteca(String codigo, String titulo, String autor,
            int anioPublicacion, boolean disponible) {

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;

        if (anioPublicacion > 1900) {
            this.anioPublicacion = anioPublicacion;
        } else {
            this.anioPublicacion = 2000;
        }

        this.disponible = disponible;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public abstract double calcularMulta(int diasRetraso);

    public abstract void mostrarInformacion();
}
