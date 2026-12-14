package ejercicio2;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.util.Objects;

public class SuperMarket {
    private Object[] cajas;
    private int resultados;

    public SuperMarket(int numeroCajas) {
        cajas = new Object[numeroCajas];
        for (int i = 0; i < numeroCajas; i++) {
           cajas[i] = new Object();
        }
        resultados = 0;
    }

    public void pasarPorCaja(int numeroCaja, int pago) throws InterruptedException{
        synchronized (cajas[numeroCaja]){
            System.out.println("Caja "+(numeroCaja+1)+":Atendiendo a un cliente");
            Thread.sleep(5000);
            ingresar(pago);
        }
    }

    private synchronized void ingresar(int pago){
        resultados+= pago;
    }

    public static void main(String[] args) {
        int numeroClientes;
        int numeroCajas;

        // Si no llegan los argumentos, se piden por teclado
        if (args.length == 2) {
            numeroClientes = Integer.parseInt(args[0]);
            numeroCajas = Integer.parseInt(args[1]);
        } else {
            System.out.print("Introduce el número de clientes (M): ");
            numeroClientes = Entrada.entero();
            System.out.print("Introduce el número de cajas (N): ");
            numeroCajas = Entrada.entero();
        }

        SuperMarket supermercado = new SuperMarket(numeroCajas);
        Cliente[] clientes = new Cliente[numeroClientes];

        // Se crea y arranca un hilo por cada cliente
        for (int i = 0; i < numeroClientes; i++) {
            clientes[i] = new Cliente(i + 1, supermercado, numeroCajas);
            clientes[i].start();
        }

        // El main espera a que todos los clientes terminen
        try {
            for (Cliente cliente : clientes) {
                cliente.join();
            }
        } catch (InterruptedException e) {
            System.out.println("El hilo principal ha sido interrumpido.");
        }

        System.out.println("Supermercado cerrado.");
        System.out.println("Ganancias: " + supermercado.resultados);
    }
}


