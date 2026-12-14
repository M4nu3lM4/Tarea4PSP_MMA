package ejercicio2;

public class Cliente extends Thread{
    private int numero;
    private SuperMarket superMarket;
    private int numeroCajas;

    public Cliente(int numero,SuperMarket superMarket, int numeroCajas){
        this.numero = numero;
        this.superMarket = superMarket;
        this.numeroCajas = numeroCajas;
    }

    @Override
    public void run() {
        try {
            Thread.sleep((int) (Math.random() * 2000)+ 500);
            int caja = (int) (Math.random() * numeroCajas);
            int pago = (int) (Math.random() * 100 +1);
            superMarket.pasarPorCaja(caja,pago);
        }catch (InterruptedException e){
            System.out.println("El cliente "+ numero+ " ha sido interrumpido");
        }
    }
}
