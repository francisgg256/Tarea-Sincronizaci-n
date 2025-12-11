package ejercicio4;

public class Main {
    public static void main(String[] args) {
        int N;
        int M;

        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Número de cajas: ");
        N = sc.nextInt();
        System.out.print("Número de clientes: ");
        M = sc.nextInt();

        SuperMarket superMarket = new SuperMarket(N);

        Thread[] clientes = new Thread[M];
        System.out.println("Creando clientes...");

        for (int i = 0; i < M; i++) {
            clientes[i] = new Thread(new Cliente(i + 1, superMarket), "Cliente-" + (i + 1));
            clientes[i].start();
        }

        for (int i = 0; i < M; i++) {
            try {
                clientes[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Supermercado cerrado.");
        System.out.printf("Ganancias: %.2f .%n",
                superMarket.getResultados());
    }
}

