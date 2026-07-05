package ISP;

public class Multifuncional implements Impresora, Escaner {

    @Override
    public void imprimir() {

        System.out.println("Imprimiendo documento...");

    }

    @Override
    public void escanear() {

        System.out.println("Escaneando documento...");

    }

}