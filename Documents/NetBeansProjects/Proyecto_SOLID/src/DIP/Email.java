package DIP;

public class Email implements Notificacion {

    @Override
    public void enviar(String mensaje) {

        System.out.println("Correo enviado: " + mensaje);

    }

}