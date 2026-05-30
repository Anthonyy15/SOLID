
package sistemabibliotecapoo;

public class Tesis extends MaterialBiblioteca {

    private String tema;
    private String departamento;

    public Tesis(String codigo, String titulo, String autor,
            int anioPublicacion, boolean disponible,
            String tema, String departamento) {

        super(codigo, titulo, autor, anioPublicacion, disponible);

        this.tema = tema;
        this.departamento = departamento;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.5;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("TESIS");
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Tema: " + tema);
        System.out.println("Departamento: " + departamento);
    }
}
