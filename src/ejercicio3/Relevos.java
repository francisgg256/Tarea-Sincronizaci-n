package ejercicio3;

public class Relevos {
    public static void main(String[] args) {
        Carrera carrera = new Carrera(4);

        Thread h1 = new Thread(new Corredor(1, carrera));
        Thread h2 = new Thread(new Corredor(2, carrera));
        Thread h3 = new Thread(new Corredor(3, carrera));
        Thread h4 = new Thread(new Corredor(4, carrera));

        System.out.println("Todos los hilos creados.");
        h1.start();
        h2.start();
        h3.start();
        h4.start();

        System.out.println("Doy la salida!!");

        try {
            h1.join();
            h2.join();
            h3.join();
            h4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Todos los hilos terminaron.");
    }
}

