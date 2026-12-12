package ejercicio1;

public class Testigo {

    private int turnos = 0;

    public synchronized void  esperarTurno(int numeroHilo) throws InterruptedException{
        while (turnos != numeroHilo){
            wait();
        }
    }

    public synchronized void pasarTestigo(int siguienteHilo){
        turnos = siguienteHilo;
        notifyAll();
    }


}
