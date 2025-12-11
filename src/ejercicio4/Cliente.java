package ejercicio4;

public class Cliente implements Runnable {
    private int id;
    private SuperMarket superMarket;

    public Cliente(int id, SuperMarket superMarket) {
        this.id = id;
        this.superMarket = superMarket;
    }

    @Override
    public void run() {
        try {
            System.out.println("Cliente " + id + " comprando...");
            Thread.sleep(1000 + (int)(Math.random() * 2000));

            int numCajas = superMarket.getNumCajas();
            int caja = (int)(Math.random() * numCajas) + 1;
            double importe = 5 + Math.random() * 45;

            System.out.printf("Cliente %d va a la caja %d%n", id, caja);
            superMarket.cobrar(caja, importe);
            System.out.println("Cliente " + id + " ha terminado.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

