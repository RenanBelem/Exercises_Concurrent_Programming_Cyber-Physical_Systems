class MinhaThread extends Thread{
    String nome;
    public MinhaThread(String nome){
        this.nome = nome;

    }
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println(this.nome + ", " + i);
        }
    }
}

class MinhaThread2 extends Thread{
    public void run() {
        System.out.println("Bem vindo!");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Adeus!");
    }
}

public class Main2{
    public static void main(String[] args) throws InterruptedException{
        System.out.println("Inicio");
        MinhaThread2 thread1 = new MinhaThread2();
        //MinhaThread thread2 = new MinhaThread("Minha thread 2");
        thread1.start();
        //thread2.start();
        //Thread.sleep(5000);
        thread1.join();
        //thread2.join();
        System.out.println("Fim");
    }
}