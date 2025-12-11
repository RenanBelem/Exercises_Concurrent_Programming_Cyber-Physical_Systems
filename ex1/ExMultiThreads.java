import java.util.Random;

class ThreadInicia extends Thread{
    private int inicio;
    private int fim;
    private Double[] vetor;
    public ThreadInicia(int inicio, int fim, Double[] vetor){
        this.inicio = inicio;
        this.fim = fim;
        this.vetor = vetor;
    }
    public void run() {
        Random rand = new Random(1);
        for(int i=this.inicio; i<this.fim; i++)
            this.vetor[i] = rand.nextDouble();
    }
}

class ThreadConta extends Thread{
    private int inicio;
    private int fim;
    private Double[] vetor;
    public ThreadConta(int inicio, int fim, Double[] vetor){
        this.inicio = inicio;
        this.fim = fim;
        this.vetor = vetor;
    }
    public void run() {
        Random rand = new Random(1);
        for(int i=this.inicio; i<this.fim; i++)
            this.vetor[i] = rand.nextDouble();
    }
}

public class ExMultiThreads{
    public static void main(String[] args) throws InterruptedException {
        Double[] vetor = new Double[2_000_000];
        ThreadInicia thread1 = new ThreadInicia(0, 1_000_000, vetor);
        ThreadInicia thread2 = new ThreadInicia(1_000_000, 2_000_000, vetor);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println("Encerrou inicialização");

        //computa e exibe qntd de valores no vetor maiores que 0.25 e menores que 0.75


    }
}