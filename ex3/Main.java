
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;

public class Main {
    public static ArrayList<String> listFilesFromFolder(String folder) {
        ArrayList<String> arquivos = new ArrayList<>();
        File pasta = new File(folder);
        File[] files = pasta.listFiles();
        for (File file : files) {
            if (file.isFile()) {
                arquivos.add(file.getAbsolutePath());
            }
        }
        return arquivos;
    }

    public static void readFilesByte(String arquivo){
        Integer[] caracteres = new Integer[256];
        for(int i = 0; i<caracteres.length; i++){
            caracteres[i] = 0;
        }
        try(FileInputStream fis = new FileInputStream(arquivo)){
            int byteLido;
            while ((byteLido = fis.read()) != -1){
                caracteres[(int) byteLido] = caracteres[(int) byteLido] +1;
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        for (int i = 0; i<caracteres.length; i++){
            System.out.println(i+""+caracteres[i]);
        }

    }
    public static void main(String[] args) throws InterruptedException {
        //lugar do arquivo
        ArrayList<String> arquivos = listFilesFromFolder("C:\\Users\\henrique.conceicao\\Downloads\\EXS_1e2\\amostra");
        System.out.println(arquivos);
        /*multithread
            a.Ler a fração dos arquivos da thread
            b.Conta ocorrencia dos caracteres
         */
        /*main
            a.Espera as threads
            b.Soma ocorrencia de todos os caracteres

         dica para o exercicio: ler o char no arquivo, converter pra int (tabela ascii),
          e incrementar indice do inteiro num vetor
*/
    }
}


/*
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    private static final int NUM_THREADS = 4;
    private static final int ASCII_RANGE = 256; // Limite para caracteres ASCII (0-255)
    private static AtomicInteger[] globalCounts = new AtomicInteger[ASCII_RANGE];

    public static ArrayList<String> listFilesFromFolder(String folder) {
        ArrayList<String> arquivos = new ArrayList<>();
        File pasta = new File(folder);
        File[] files = pasta.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().toLowerCase().endsWith(".txt")) {
                    arquivos.add(file.getAbsolutePath());
                }
            }
        }
        return arquivos;
    }

    static class CharacterCounter implements Runnable {
        private final ArrayList<String> filesToProcess;

        public CharacterCounter(ArrayList<String> filesToProcess) {
            this.filesToProcess = filesToProcess;
        }

        @Override
        public void run() {
            int[] localCounts = new int[ASCII_RANGE];

            for (String filePath : filesToProcess) {
                try (FileReader reader = new FileReader(filePath)) {
                    int c;
                    while ((c = reader.read()) != -1) {
                        // Considera apenas caracteres ASCII (0-255)
                        if (c >= 0 && c < ASCII_RANGE) {
                            localCounts[c]++;
                        }
                    }
                } catch (IOException e) {
                    System.err.println("Erro ao ler o arquivo: " + filePath);
                    e.printStackTrace();
                }
            }

            // Atualiza a contagem global
            for (int i = 0; i < localCounts.length; i++) {
                if (localCounts[i] > 0) {
                    globalCounts[i].addAndGet(localCounts[i]);
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Inicializa o array de contagens globais
        for (int i = 0; i < globalCounts.length; i++) {
            globalCounts[i] = new AtomicInteger(0);
        }

        ArrayList<String> arquivos = listFilesFromFolder("C:\\Users\\henrique.conceicao\\Downloads\\EXS_1e2\\amostra");
        System.out.println("Arquivos encontrados: " + arquivos.size());

        if (arquivos.isEmpty()) {
            System.out.println("Nenhum arquivo .txt encontrado no diretório.");
            return;
        }

        // Divide os arquivos entre as threads
        int filesPerThread = arquivos.size() / NUM_THREADS;
        ArrayList<Thread> threads = new ArrayList<>();

        long startTime = System.currentTimeMillis();

        // Cria e inicia as threads
        for (int i = 0; i < NUM_THREADS; i++) {
            int start = i * filesPerThread;
            int end = (i == NUM_THREADS - 1) ? arquivos.size() : start + filesPerThread;

            ArrayList<String> subset = new ArrayList<>(arquivos.subList(start, end));
            Thread thread = new Thread(new CharacterCounter(subset));
            thread.start();
            threads.add(thread);
        }

        // Espera todas as threads terminarem
        for (Thread thread : threads) {
            thread.join();
        }

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        // Imprime os resultados para letras do alfabeto (A-Z e a-z)
        System.out.println("\nContagem de caracteres ASCII:");
        for (char c = 'A'; c <= 'Z'; c++) {
            int upperCount = globalCounts[c].get();
            int lowerCount = globalCounts[Character.toLowerCase(c)].get();
            System.out.println(c + "/" + Character.toLowerCase(c) + ": " + (upperCount + lowerCount));
        }

        System.out.println("\nTempo de execução: " + executionTime + " ms");
    }
}*/