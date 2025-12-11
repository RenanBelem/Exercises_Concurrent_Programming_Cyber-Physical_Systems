import java.util.Random;

public class TDE {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca(10); // livros

        // usuários como threads
        for (int i = 1; i <= 3; i++) {
            new Thread(new Usuario(i, biblioteca)).start();
        }
    }
}

class Biblioteca {
    private final boolean[] livros; // disponibilidade

    public Biblioteca(int numLivros) {
        livros = new boolean[numLivros];
        for (int i = 0; i < numLivros; i++) {
            livros[i] = true;
        }
    }

    // pede o empréstimo de um livro (aguarda se não estiver disponivel)
    public synchronized void emprestar(int idLivro, int idUsuario) {
        while (!livros[idLivro]) {
            System.out.printf("Usuário %d – Esperando livro %d ficar disponível%n", idUsuario, idLivro);
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        livros[idLivro] = false;
        System.out.printf("Usuário %d – Emprestou livro %d%n", idUsuario, idLivro);
    }

    // Devolve um livro
    public synchronized void devolver(int idLivro, int idUsuario) {
        livros[idLivro] = true;
        System.out.printf("Usuário %d – Devolveu livro %d%n", idUsuario, idLivro);
        notifyAll(); // acorda todos os que estão esperando
    }
}

// usuário - thread
class Usuario implements Runnable {
    private final int idUsuario;
    private final Biblioteca biblioteca;
    private final Random random = new Random();

    public Usuario(int idUsuario, Biblioteca biblioteca) {
        this.idUsuario = idUsuario;
        this.biblioteca = biblioteca;
    }

    public void run() {
        while (true) {
            int livroEscolhido = random.nextInt(10); // escolher livros
            biblioteca.emprestar(livroEscolhido, idUsuario);

            try {
                Thread.sleep(1000 + random.nextInt(1001)); // 1 a 2 segundos com o livro
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            biblioteca.devolver(livroEscolhido, idUsuario);

            try {
                Thread.sleep(1000 + random.nextInt(1001)); // 1 a 2 segundos antes de tentar outro livro
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
