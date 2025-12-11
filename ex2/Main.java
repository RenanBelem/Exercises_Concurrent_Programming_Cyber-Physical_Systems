import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Fila fila = new Fila(10);
        int X = 1000; // tempo dos produtores (1 segundo)
        int Y = 1500; // tempo dos consumidores (1.5 segundos)

        for (int i = 1; i <= 3; i++) {
            new Thread(new Produtor(i, fila, X)).start();
        }

        for (int i = 1; i <= 2; i++) {
            new Thread(new Consumidor(i, fila, Y)).start();
        }
    }
}

class Fila {
    private final int[] buffer;
    private int inicio = 0;
    private int fim = 0;
    private int tamanho = 0;
    private final int capacidade;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        buffer = new int[capacidade];
    }

    public synchronized void inserir(int valor, int id) {
        while (tamanho == capacidade) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        buffer[fim] = valor;
        fim = (fim + 1) % capacidade;
        tamanho++;
        System.out.printf("Produtor %02d – Inseriu %d na fila%n", id, valor);
        notifyAll();
    }

    public synchronized int retirar(int id) {
        while (tamanho == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return -1;
            }
        }
        int valor = buffer[inicio];
        inicio = (inicio + 1) % capacidade;
        tamanho--;
        System.out.printf("Consumidor %02d – Retirou %d da fila%n", id, valor);
        notifyAll(); 
        return valor;
    }
}

class Produtor implements Runnable {
    private final int id;
    private final Fila fila;
    private final int tempo;
    private final Random random = new Random();

    public Produtor(int id, Fila fila, int tempo) {
        this.id = id;
        this.fila = fila;
        this.tempo = tempo;
    }

    public void run() {
        while (true) {
            int numero = random.nextInt(100);
            fila.inserir(numero, id);
            try {
                Thread.sleep(tempo);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

class Consumidor implements Runnable {
    private final int id;
    private final Fila fila;
    private final int tempo;

    public Consumidor(int id, Fila fila, int tempo) {
        this.id = id;
        this.fila = fila;
        this.tempo = tempo;
    }

    public void run() {
        while (true) {
            fila.retirar(id);
            try {
                Thread.sleep(tempo);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
