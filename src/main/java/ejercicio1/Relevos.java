package ejercicio1;

public class Relevos {
    public static void main(String[] args) {
        Testigo testigo = new Testigo();
        Corredor[] corredores = new Corredor[4];

        //Se crean los hilos y se quedan epserando
        for (int i = 0; i < corredores.length; i++) {
            corredores[i] = new Corredor(i+1,testigo);
            corredores[i].start();
        }

        System.out.println("Todos los hilos creados.");
        System.out.println("Doy la salida!!");
        testigo.pasarTestigo(1);
        try {
            for (Corredor corredor : corredores){
                corredor.join();
            }
        } catch (InterruptedException e) {
            System.out.println("ERROR: El hilo principal ha sido interrumpido.");
        }
        System.out.println("Todos los hilos terminaron.");
    }
}
