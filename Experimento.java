package arvoreTree;

import java.util.*;

// Renomeada para Experimento para encapsular toda a lógica
public class Experimento {

    public static void main(String[] args) {
        System.out.println("===== Comparação de Desempenho BST e AVL =====");
        
        // Tamanhos dos datasets
        int[] tamanhos = {1000, 10000, 50000, 100000};
        final int REPETICOES = 10; // Repetir cada experimento 10 vezes 

        for (int n : tamanhos) {
            System.out.println("\n===== Dataset de " + n + " elementos (" + REPETICOES + " repetições) =====");

            // Geração de dados (uma única vez por tamanho)
            int[] dadosAleatorio = gerarAleatorio(n);
            int[] dadosOrdenado = gerarOrdenado(n);
            int[] dadosQuaseOrdenado = gerarQuaseOrdenado(n);
            
            // Rodar experimentos para cada cenário
            rodarExperimento("Aleatório", dadosAleatorio, REPETICOES);
            rodarExperimento("Ordenado", dadosOrdenado, REPETICOES);
            rodarExperimento("Quase Ordenado", dadosQuaseOrdenado, REPETICOES);
        }
    }

    // Método principal de rodar o experimento, agora aceitando o número de repetições
    private static void rodarExperimento(String tipo, int[] dadosOriginais, int repeticoes) {
        System.out.println("\n--- " + tipo + " ---");
        
        // Arrays para armazenar os tempos totais acumulados em nanossegundos
        long totalTempoBSTInsere = 0;
        long totalTempoBSTBusca = 0;
        long totalTempoBSTRemove = 0;
        long totalTempoAVLInsere = 0;
        long totalTempoAVLBusca = 0;
        long totalTempoAVLRemove = 0;

        for (int r = 0; r < repeticoes; r++) {
            // Cria uma cópia dos dados para garantir que a inserção comece do zero em cada repetição
            int[] dados = Arrays.copyOf(dadosOriginais, dadosOriginais.length);

            // ==================== PREPARAÇÃO DAS OPERAÇÕES ====================
            // 30% buscas (metade existentes, metade não existentes)
            List<Integer> buscas = gerarBuscas(dados);
            // 10% remoções (garante que os elementos a remover existam no BST/AVL)
            int[] remov = Arrays.copyOfRange(dados, 0, dados.length / 10);
            
            // -------------------- BST --------------------
            ArvoreBinaria bst = new ArvoreBinaria();
            
            // Inserção
            long inicio = System.nanoTime();
            for (int valor : dados) bst.insere(valor);
            long fim = System.nanoTime();
            totalTempoBSTInsere += (fim - inicio);

            // Pesquisa
            inicio = System.nanoTime();
            for (int valor : buscas) bst.pesquisa(valor);
            fim = System.nanoTime();
            totalTempoBSTBusca += (fim - inicio);

            // Remoção
            inicio = System.nanoTime();
            for (int valor : remov) bst.remove(valor);
            fim = System.nanoTime();
            totalTempoBSTRemove += (fim - inicio);
            
            // -------------------- AVL --------------------
            AVLTree avl = new AVLTree();
            
            // Inserção
            inicio = System.nanoTime();
            for (int valor : dados) avl.insere(valor);
            fim = System.nanoTime();
            totalTempoAVLInsere += (fim - inicio);
            
            // Pesquisa
            inicio = System.nanoTime();
            for (int valor : buscas) avl.pesquisa(valor);
            fim = System.nanoTime();
            totalTempoAVLBusca += (fim - inicio);
            
            // Remoção
            inicio = System.nanoTime();
            for (int valor : remov) avl.remove(valor);
            fim = System.nanoTime();
            totalTempoAVLRemove += (fim - inicio);
        }

        // ==================== IMPRESSÃO DOS TEMPOS MÉDIOS ====================
        double fatorConversao = 1_000_000_000.0;
        
        // BST - Tempos Médios
        System.out.printf("BST Inserção: %.9f s%n", (totalTempoBSTInsere / (double) repeticoes) / fatorConversao);
        System.out.printf("BST Pesquisa: %.9f s%n", (totalTempoBSTBusca / (double) repeticoes) / fatorConversao);
        System.out.printf("BST Remoção: %.9f s%n", (totalTempoBSTRemove / (double) repeticoes) / fatorConversao);

        // AVL - Tempos Médios
        System.out.printf("AVL Inserção: %.9f s%n", (totalTempoAVLInsere / (double) repeticoes) / fatorConversao);
        System.out.printf("AVL Pesquisa: %.9f s%n", (totalTempoAVLBusca / (double) repeticoes) / fatorConversao);
        System.out.printf("AVL Remoção: %.9f s%n", (totalTempoAVLRemove / (double) repeticoes) / fatorConversao);
    }

    // ----- Métodos auxiliares para geração de datasets (mantidos) -----
    private static int[] gerarAleatorio(int n) {
        Random rand = new Random();
        int[] v = new int[n];
        // Multiplica por 10 para garantir que existam números não inseridos para a busca de inexistentes
        for (int i = 0; i < n; i++) v[i] = rand.nextInt(n * 10); 
        return v;
    }

    private static int[] gerarOrdenado(int n) {
        int[] v = new int[n];
        for (int i = 0; i < n; i++) v[i] = i;
        return v;
    }

    private static int[] gerarQuaseOrdenado(int n) {
        int[] v = gerarOrdenado(n);
        Random rand = new Random();
        int trocas = n / 10; // 10% dos elementos fora de ordem
        for (int i = 0; i < trocas; i++) {
            int a = rand.nextInt(n);
            int b = rand.nextInt(n);
            int tmp = v[a];
            v[a] = v[b];
            v[b] = tmp;
        }
        return v;
    }

    // Gera 30% de buscas (metade existente, metade não existente)
    private static List<Integer> gerarBuscas(int[] dados) {
        List<Integer> buscas = new ArrayList<>();
        Random rand = new Random();
        int qtd = dados.length * 30 / 100;

        // Metade existentes (escolhe aleatoriamente do array de dados)
        for (int i = 0; i < qtd / 2; i++) {
            buscas.add(dados[rand.nextInt(dados.length)]);
        }
        // Metade inexistentes (usa valores negativos para garantir que não existam)
        for (int i = 0; i < qtd / 2; i++) {
            // Usa n * 10, o mesmo range do gerarAleatorio, e subtrai 1 para evitar o zero
            buscas.add(-rand.nextInt(dados.length * 10) - 1); 
        }

        return buscas;
    }
}