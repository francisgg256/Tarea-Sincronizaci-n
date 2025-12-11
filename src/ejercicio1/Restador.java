package ejercicio1;

public class Restador implements Runnable {
    private Contador contador;

    public Restador(String name, Contador c) {
        this.contador = c;
    }

    @Override
    public void run() {
        for (int i = 0; i < 300; i++) {
            try {
                contador.decrementa();
                Thread.sleep(50 + (int)(Math.random() * 100));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println(Thread.currentThread().getName() +
                " termina. Valor = " + contador.valor());
    }
}

