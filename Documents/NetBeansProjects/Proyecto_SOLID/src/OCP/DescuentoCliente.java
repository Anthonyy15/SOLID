package OCP;

public class DescuentoCliente implements Descuento {

    @Override
    public double calcular(double precio) {
        return precio * 0.90;
    }

}