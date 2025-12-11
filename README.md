# Exercícios de Programação Concorrente e Sistemas Ciberfísicos

Este repositório contém uma coleção de exercícios práticos focados em **MultiThreading**, **Performance** e **Sincronização** em Java. Os exercícios simulam cenários comuns em sistemas ciberfísicos, variando desde o paralelismo de dados simples até a gestão complexa de recursos compartilhados.

## Estrutura do Projeto

O projeto está dividido em 4 módulos (pastas), cada um abordando um padrão de projeto ou desafio de concorrência específico.

### 📂 Exercício 1: Introdução e Paralelismo de Dados

Foca nos conceitos fundamentais de Threads, ciclo de vida e otimização de processamento de vetores.

  * **Arquivos:** `Main.java`, `ExMultiThreads.java`
  * **Conceitos Chave:**
      * Extensão da classe `Thread`.
      * Controle de execução: `start()`, `sleep()`, `join()`.
      * **Data Parallelism:** Divisão de um vetor massivo (2 milhões de posições) em segmentos para inicialização paralela, reduzindo o tempo total de processamento.

### 📂 Exercício 2: Produtor-Consumidor (Bounded Buffer)

Implementação clássica do problema de coordenação entre processos que geram dados e processos que consomem dados em velocidades diferentes.

  * **Arquivos:** `Main.java`
  * **Conceitos Chave:**
      * **Monitores:** Uso de blocos `synchronized`.
      * **Guarded Blocks:** Uso de `wait()` e `notifyAll()` para controle de fluxo.
      * **Buffer Circular:** Implementação manual de uma fila com capacidade limitada.
      * **Cenário:** Produtores bloqueiam quando o buffer está cheio; Consumidores bloqueiam quando o buffer está vazio.

### 📂 Exercício 3: Processamento de Arquivos (I/O Bound)

Foca no processamento paralelo de tarefas intensivas de Entrada/Saída (I/O), simulando a leitura de múltiplos logs ou dados de sensores.

  * **Arquivos:** `Main.java` (Contagem de char), `ExMultiThreads.java` (Revisitado)
  * **⚠️ IMPORTANTE:** Antes de executar este exercício, **certifique-se de descompactar os arquivos de notícias** (`sample_news-100.zip` e `all_news-1210.zip`). O código precisa acessar a pasta contendo os arquivos `.txt` individuais para realizar a leitura.
  * **Conceitos Chave:**
      * **Map-Reduce (Simplificado):** Threads processam subconjuntos de arquivos independentemente (Map) e somam os resultados em uma variável global (Reduce).
      * **Atomicidade:** Introdução a `AtomicInteger` ou estratégias de travamento para somar os resultados parciais sem *Race Conditions*.
      * Manipulação de arquivos e leitura de bytes (ASCII).

### 📂 Exercício 4: Gestão de Recursos (TDE - Biblioteca)

Simulação de um sistema onde múltiplos agentes competem por recursos específicos e limitados.

  * **Arquivos:** `TDE.java`, `Instruções TDE.docx`
  * **Conceitos Chave:**
      * **Gerenciamento de Estado Compartilhado:** Um array de booleanos representa a disponibilidade dos recursos (Livros).
      * **Wait/Notify Pattern:** Implementação robusta onde usuários aguardam ("dormem") até que o recurso específico seja liberado.
      * **Simulação Estocástica:** Uso de `Random` e `Thread.sleep` para simular comportamentos imprevisíveis de usuários e tempos de uso variados.

-----

## Como Executar

Cada exercício possui seu próprio método `main`. Para executar qualquer um dos cenários:

1.  Navegue até a pasta do exercício desejado.
2.  **Pré-requisito (Exercício 3):** Extraia os arquivos de dados para a pasta correta.
3.  Compile os arquivos Java:
    ```bash
    javac *.java
    ```
4.  Execute a classe principal (geralmente `Main` ou o nome do exercício, ex: `TDE`):
    ```bash
    java Main
    # ou
    java TDE
    ```

## Requisitos

  * Java JDK 8 ou superior.

-----
