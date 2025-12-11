package ejercicio2;

public class Main {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();
        Thread prod = new Productor(buffer);
        Thread cons = new Consumidor(buffer);

        prod.start();
        cons.start();

        try {
            prod.join();
            cons.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Fin de la simulación productor–consumidor");
    }
}

