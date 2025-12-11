package ejercicio1;

public class Sumador extends Thread {
    private Contador contador;

    public Sumador(String name, Contador c) {
        super(name);
        this.contador = c;
    }

    @Override
    public void run() {
        for (int i = 0; i < 300; i++) {
            try {
                contador.incrementa();
                Thread.sleep(50 + (int)(Math.random() * 100));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println(getName() + " termina. Valor = " + contador.valor());
    }
}

