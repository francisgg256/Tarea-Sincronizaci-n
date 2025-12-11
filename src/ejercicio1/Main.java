package ejercicio1;

public class Main {
    public static void main(String[] args) {
        Contador contador = new Contador(100);

        Sumador sumador = new Sumador("Sumador", contador);
        Restador restadorRunnable = new Restador("Restador", contador);
        Thread restador = new Thread(restadorRunnable, "Restador");

        sumador.start();
        restador.start();

        try {
            sumador.join();
            restador.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Valor final del contador = " + contador.valor());
    }
}

