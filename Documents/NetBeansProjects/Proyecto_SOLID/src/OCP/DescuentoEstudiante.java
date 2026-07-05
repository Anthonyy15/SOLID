package OCP;

public class DescuentoEstudiante implements Descuento {

    @Override
    public double calcular(double precio) {
        return precio * 0.80;
    }

}