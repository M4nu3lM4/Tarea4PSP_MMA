package ejercicio1;

public class Testigo {

    //Numero del hilo(corredor)
    private int turnos = 0;

    //Creo el metodo para que el hilo espere a que sea su turno
    public synchronized void esperarTurno(int numeroHilo) throws InterruptedException{
        while (turnos != numeroHilo){
            wait();
        }
    }
    //Creo el metodo pasarTestigo que indica a que hilo / corredor le toca y avisa al resto
    public synchronized void pasarTestigo(int siguienteHilo){
        turnos = siguienteHilo;
        notifyAll();
    }


}
