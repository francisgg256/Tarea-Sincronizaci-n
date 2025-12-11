package ejercicio2;

import java.util.Random;

public class Productor extends Thread {
    private final Buffer buffer;
    private final Random rnd = new Random();

    public Productor(Buffer buffer) {
        super("Productor");
        this.buffer = buffer;
    }

    private char caracterAleatorio() {
        String alfabeto = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
        return alfabeto.charAt(rnd.nextInt(alfabeto.length()));
    }

    @Override
    public void run() {
        for (int i = 0; i < 15; i++) {
            try {
                char c = caracterAleatorio();
                buffer.put(c);
                Thread.sleep(rnd.nextInt(101));      // 0–100 ms [file:2]
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}


