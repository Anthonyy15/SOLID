
package sistemabibliotecapoo;
import java.util.ArrayList;
public class Biblioteca {
    private ArrayList<Usuario> listaUsuarios;
    private ArrayList<MaterialBiblioteca> listaMateriales;
    private ArrayList<Prestamo> listaPrestamos;

    public Biblioteca() {

        listaUsuarios = new ArrayList<>();
        listaMateriales = new ArrayList<>();
        listaPrestamos = new ArrayList<>();
    }

    public void agregarUsuario(Usuario u) {

        listaUsuarios.add(u);
    }

    public void agregarMaterial(MaterialBiblioteca m) {

        listaMateriales.add(m);
    }

    public void agregarPrestamo(Prestamo p) {

        listaPrestamos.add(p);
    }

    public void mostrarUsuarios() {

        System.out.println("\n=== USUARIOS ===");

        for (Usuario u : listaUsuarios) {

            u.mostrarDatos();
            System.out.println("----------------");
        }
    }

    public void mostrarMateriales() {

        System.out.println("\n=== MATERIALES ===");

        for (MaterialBiblioteca m : listaMateriales) {

            m.mostrarInformacion();
            System.out.println("----------------");
        }
    }

    public void mostrarPrestamos() {

        System.out.println("\n=== PRESTAMOS ===");

        for (Prestamo p : listaPrestamos) {

            p.mostrarPrestamo();
            System.out.println("----------------");
        }
    }

    public void realizarPrestamo() {

        if (listaUsuarios.isEmpty()) {

            System.out.println("No existen usuarios");
            return;
        }

        if (listaMateriales.isEmpty()) {

            System.out.println("No existen materiales");
            return;
        }

        Usuario usuario = listaUsuarios.get(0);

        MaterialBiblioteca material = listaMateriales.get(0);

        if (!material.isDisponible()) {

            System.out.println("Material no disponible");
            return;
        }

        material.setDisponible(false);

        Prestamo prestamo = new Prestamo(
                usuario,
                material,
                "27/05/2026",
                "03/06/2026"
        );

        prestamo.calcularMulta(3);

        listaPrestamos.add(prestamo);

        System.out.println("Prestamo realizado");
    }
}