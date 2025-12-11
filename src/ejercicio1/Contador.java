package ejercicio1;

public class Contador {
    private int c;
    private boolean turnoSumador = true;

    public Contador(int c) { this.c = c; }

    public synchronized void incrementa() throws InterruptedException {
        while (!turnoSumador) {
            wait();
        }
        c++;
        turnoSumador = false;
        notifyAll();
    }

    public synchronized void decrementa() throws InterruptedException {
        while (turnoSumador) {
            wait();
        }
        c--;
        turnoSumador = true;
        notifyAll();
    }

    public synchronized int valor() {
        return c;
    }
}

