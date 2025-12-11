package ejercicio3;

public class Corredor implements Runnable {
    private int id;
    private Carrera carrera;

    public Corredor(int id, Carrera carrera) {
        this.id = id;
        this.carrera = carrera;
    }

    @Override
    public void run() {
        try {
            carrera.esperarTurno(id);
            System.out.println("Soy el hilo " + id + ", corriendo...");
            Thread.sleep(2000);
            if (id < 4) {
                System.out.println("Terminé. Paso el testigo al hilo " + (id + 1));
            } else {
                System.out.println("Terminé!");
            }
            carrera.pasarTestigo();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

