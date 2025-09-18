
package Sumas; // Indica que esta clase pertenece al paquete Sumas

/**
 * Clase principal que crea y ejecuta dos hilos para realizar sumas.
 */
public class inicio {

    public static void main(String[] args) {

        // Crea dos objetos de tipo 'hilo' con diferente tipo de suma
        hilo h1 = new hilo(1); 
        hilo h2 = new hilo(2); 

        // Crea dos objetos Thread y les asigna los Runnable creados (h1 y h2)
        Thread t1 = new Thread(h1);
        Thread t2 = new Thread(h2);

        // Inicia ambos hilos en paralelo (cada uno ejecutará su método run)
        t1.start();
        t2.start();

        // Mensaje que indica que los hilos ya han sido iniciados
        System.out.println("Hilos iniciados..........");
    }
}
