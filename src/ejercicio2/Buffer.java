package ejercicio2;

public class Buffer {
    private final char[] datos = new char[6];
    private int contador = 0;

    public synchronized void put(char c) throws InterruptedException {
        while (contador == datos.length) {
            wait();
        }
        datos[contador] = c;
        contador++;
        System.out.println("Depositado el caracter " + c + " en el buffer");
        notifyAll();
    }

    public synchronized char get() throws InterruptedException {
        while (contador == 0) {
            wait();
        }
        contador--;
        char c = datos[contador];
        System.out.println("Recogido el caracter " + c + " del buffer");
        notifyAll();
        return c;
    }
}

