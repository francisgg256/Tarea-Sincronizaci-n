package ejercicio4;

public class SuperMarket {
    private int numCajas;
    private double resultados = 0;

    public SuperMarket(int numCajas) {
        this.numCajas = numCajas;
    }

    public synchronized void cobrar(int idCaja, double importe) {
        try {
            Thread.sleep(500 + (int)(Math.random() * 1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        resultados += importe;
        System.out.printf("Cliente atendido en caja %d, paga %.2f euros%n", idCaja, importe);
    }

    public synchronized double getResultados() {
        return resultados;
    }

    public int getNumCajas() {
        return numCajas;
    }
}

