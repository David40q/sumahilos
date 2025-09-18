package Sumas; // Define el paquete donde se encuentra esta clase

public class hilo implements Runnable {

    // Atributo para indicar qué tipo de suma se va a realizar
    private int tipo;
 int random100 = (int) (Math.random() * 100) + 1;   
 int suma1 = 0;
 int random150 = (int) (Math.random() * 51) + 100; 
 int suma2 = 0;
   // constructor que va a realizar el tipo de suma
    public hilo(int tipo) {
        this.tipo = tipo;
    }

    //Método run() que se ejecuta cuando el hilo comienza.
    
    @Override
    public void run() {

        // Usamos switch para ejecutar un caso dependiendo del tipo recibido
        switch (tipo) {

            case 1:
                // Bucle que suma todos los números desde 1 hasta random100
                for (int i = 1; i <= random100; i++) {
                    suma1 += i; // Se acumula el número actual en suma1
                    System.out.println(suma1); // Se imprime el resultado parcial

                    try {
                        Thread.sleep(300); // Pausa de 300ms para observar cada suma parcial
                    } catch (InterruptedException e) {
                        e.printStackTrace(); // Muestra el error si el hilo es interrumpido
                    }
                }

                // Mensajes finales con el número aleatorio y el resultado total de la suma
                System.out.println("Número aleatorio: " + random100);
                System.out.println("La suma de 1 hasta " + random100 + " es: " + suma1);
                break;

            case 2:
                // Bucle que suma todos los números desde 100 hasta random150
                for (int i = 100; i <= random150; i++) {
                    suma2 += i; // Se acumula el número actual en suma2
                    System.out.println(suma2); // Se imprime el resultado parcial

                    try {
                        Thread.sleep(300); // Pausa de 00ms para observar cada suma parcial
                    } catch (InterruptedException e) {
                        e.printStackTrace(); // Muestra el error si el hilo es interrumpido
                    }
                }

                // Mensajes finales con el número aleatorio y el resultado total de la suma
                System.out.println("Número aleatorio: " + random150);
                System.out.println("La suma de 100 hasta " + random150 + " es: " + suma2);
                break;

        }
    }
}
