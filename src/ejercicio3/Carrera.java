package ejercicio3;

public class Carrera {
    private int turno = 1;
    private final int totalCorredores;

    public Carrera(int totalCorredores) {
        this.totalCorredores = totalCorredores;
    }

    public synchronized void esperarTurno(int id) throws InterruptedException {
        while (id != turno) {
            wait();
        }
    }

    public synchronized void pasarTestigo() {
        if (turno < totalCorredores) {
            turno++;
        } else {
            turno = 0;
        }
        notifyAll();
    }

    public synchronized boolean carreraTerminada() {
        return turno == 0;
    }
}

