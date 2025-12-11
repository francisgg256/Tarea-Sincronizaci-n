package ejercicio2;

import java.util.Random;

public class Consumidor extends Thread {
    private final Buffer buffer;
    private final Random rnd = new Random();

    public Consumidor(Buffer buffer) {
        super("Consumidor");
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 0; i < 15; i++) {
            try {
                buffer.get();
                Thread.sleep(rnd.nextInt(1001));
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}

