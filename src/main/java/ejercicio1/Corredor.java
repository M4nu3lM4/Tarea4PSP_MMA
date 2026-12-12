package ejercicio1;

import javax.naming.InterruptedNamingException;

public class Corredor extends Thread{
    private int numero;
    private Testigo testigo;

    public Corredor(int numero,Testigo testigo){
        this.numero = numero;
        this.testigo = testigo;
    }

    @Override
    public void run() {
        try {
            testigo.esperarTurno(numero);
            System.out.println("Soy el hilo "+numero+ ", corriendo...");

            if (numero < 4){
                System.out.println("Terminé. Paso el testigo al hilo "+(numero+1));
                Thread.sleep(2000);
                testigo.pasarTestigo(numero+1);
            }else {
                System.out.println("Terminé!");
            }
        } catch (InterruptedException e) {
            System.out.println("ERROR: el hilo "+ numero+ " ha sido interrumpido.");
        }
    }
}
