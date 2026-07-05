package DIP;

public class Cliente {

    private Notificacion notificacion;

    public Cliente(Notificacion notificacion) {

        this.notificacion = notificacion;

    }

    public void comprar() {

        notificacion.enviar("Gracias por su compra.");

    }

}