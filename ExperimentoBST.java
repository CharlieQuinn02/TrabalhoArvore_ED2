package arvoreTree;

import java.util.*;

public class ExperimentoBST {

    public static void main(String[] args) {
        // Tamanhos dos datasets
        int[] tamanhos = {1000, 10000, 50000, 100000};

        for (int n : tamanhos) {
            System.out.println("\n===== Dataset de " + n + " elementos =====");

            // Aleatório
            int[] dadosAleatorio = gerarAleatorio(n);
            rodarExperimento("Aleatório", dadosAleatorio);

            // Ordenado
            int[] dadosOrdenado = gerarOrdenado(n);
            rodarExperimento("Ordenado", dadosOrdenado);

            // Quase ordenado
            int[] dadosQuaseOrdenado = gerarQuaseOrdenado(n);
            rodarExperimento("Quase Ordenado", dadosQuaseOrdenado);
        }
    }

    private static void rodarExperimento(String tipo, int[] dados) {
        System.out.println("\n--- " + tipo + " ---");

        // BST
        ArvoreBinaria bst = new ArvoreBinaria();
        long inicio = System.nanoTime();
        for (int valor : dados) bst.insere(valor);
        long fim = System.nanoTime();
        System.out.println("BST Inserção: " + ((fim - inicio) / 1_000_000_000.0) + " s");

        // 30% buscas (metade existentes, metade não existentes)
        List<Integer> buscas = gerarBuscas(dados);
        inicio = System.nanoTime();
        for (int valor : buscas) bst.pesquisa(valor);
        fim = System.nanoTime();
        System.out.println("BST Pesquisa: " + ((fim - inicio) / 1_000_000_000.0) + " s");

        // 10% remoções
        int[] remov = Arrays.copyOfRange(dados, 0, dados.length / 10);
        inicio = System.nanoTime();
        for (int valor : remov) bst.remove(valor);
        fim = System.nanoTime();
        System.out.println("BST Remoção: " + ((fim - inicio) / 1_000_000_000.0) + " s");

        // AVL
        AVLTree avl = new AVLTree();
        inicio = System.nanoTime();
        for (int valor : dados) avl.insere(valor);
        fim = System.nanoTime();
        System.out.println("AVL Inserção: " + ((fim - inicio) / 1_000_000_000.0) + " s");

        inicio = System.nanoTime();
        for (int valor : buscas) avl.pesquisa(valor);
        fim = System.nanoTime();
        System.out.println("AVL Pesquisa: " + ((fim - inicio) / 1_000_000_000.0) + " s");

        inicio = System.nanoTime();
        for (int valor : remov) avl.remove(valor);
        fim = System.nanoTime();
        System.out.println("AVL Remoção: " + ((fim - inicio) / 1_000_000_000.0) + " s");
    }

    // ----- Métodos auxiliares para geração de datasets -----
    private static int[] gerarAleatorio(int n) {
        Random rand = new Random();
        int[] v = new int[n];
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

    private static List<Integer> gerarBuscas(int[] dados) {
        List<Integer> buscas = new ArrayList<>();
        Random rand = new Random();
        int qtd = dados.length * 30 / 100;

        // Metade existentes
        for (int i = 0; i < qtd / 2; i++) {
            buscas.add(dados[rand.nextInt(dados.length)]);
        }
        // Metade inexistentes
        for (int i = 0; i < qtd / 2; i++) {
            buscas.add(-rand.nextInt(dados.length * 10) - 1);
        }

        return buscas;
    }
}
