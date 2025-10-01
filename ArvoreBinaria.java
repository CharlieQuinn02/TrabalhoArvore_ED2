package arvoreTree;

public class ArvoreBinaria {

    private static class No {
        int reg;
        No esq, dir;

        No(int reg) {
            this.reg = reg;
            this.esq = null;
            this.dir = null;
        }
    }

    private No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    // ==================== INSERÇÃO ====================
    public void insere(int reg) {
        No novo = new No(reg);
        if (raiz == null) {
            raiz = novo;
            return;
        }

        No atual = raiz;
        No pai = null;

        while (atual != null) {
            pai = atual;
            if (reg < atual.reg) {
                atual = atual.esq;
            } else if (reg > atual.reg) {
                atual = atual.dir;
            } else {
                // valor duplicado → não insere
                return;
            }
        }

        if (reg < pai.reg) {
            pai.esq = novo;
        } else {
            pai.dir = novo;
        }
    }

    // ==================== PESQUISA =================
    public boolean pesquisa(int reg) {
        No atual = raiz;
        while (atual != null) {
            if (reg == atual.reg) return true;
            if (reg < atual.reg) {
                atual = atual.esq;
            } else {
                atual = atual.dir;
            }
        }
        return false;
    }

    // ==================== REMOÇÃO ====================
    public void remove(int reg) {
        raiz = removeIterativo(raiz, reg);
    }

    private No removeIterativo(No raiz, int reg) {
        No atual = raiz;
        No pai = null;

        // Encontrar o nó
        while (atual != null && atual.reg != reg) {
            pai = atual;
            if (reg < atual.reg) {
                atual = atual.esq;
            } else {
                atual = atual.dir;
            }
        }

        if (atual == null) return raiz; // não achou

        // Caso 1: nó sem filhos
        if (atual.esq == null && atual.dir == null) {
            if (pai == null) return null; // era a raiz
            if (pai.esq == atual) pai.esq = null;
            else pai.dir = null;
            return raiz;
        }

        // Caso 2: apenas 1 filho
        if (atual.esq == null || atual.dir == null) {
            No filho = (atual.esq != null) ? atual.esq : atual.dir;
            if (pai == null) return filho; // era raiz
            if (pai.esq == atual) pai.esq = filho;
            else pai.dir = filho;
            return raiz;
        }

        // Caso 3: dois filhos → substitui pelo sucessor
        No sucessor = atual.dir;
        No paiSucessor = atual;
        while (sucessor.esq != null) {
            paiSucessor = sucessor;
            sucessor = sucessor.esq;
        }
        atual.reg = sucessor.reg;

        if (paiSucessor != atual) {
            paiSucessor.esq = sucessor.dir;
        } else {
            paiSucessor.dir = sucessor.dir;
        }

        return raiz;
    }
}
