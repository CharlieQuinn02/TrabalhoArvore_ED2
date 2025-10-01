package arvoreTree;

public class AVLTree {

    private static class No {
        int reg, altura;
        No esq, dir;

        No(int reg) {
            this.reg = reg;
            this.altura = 1;
        }
    }

    private No raiz;

    public AVLTree() {
        raiz = null;
    }

    // Inserção
    public void insere(int reg) {
        raiz = insere(raiz, reg);
    }

    private No insere(No no, int reg) {
        if (no == null) return new No(reg);

        if (reg < no.reg) {
            no.esq = insere(no.esq, reg);
        } else if (reg > no.reg) {
            no.dir = insere(no.dir, reg);
        } else {
            return no;
        }

        atualizaAltura(no);
        return balanceia(no);
    }

    // Pesquisa
    public boolean pesquisa(int reg) {
        return pesquisa(raiz, reg);
    }

    private boolean pesquisa(No no, int reg) {
        if (no == null) return false;
        if (reg == no.reg) return true;
        return reg < no.reg ? pesquisa(no.esq, reg) : pesquisa(no.dir, reg);
    }

    // Remoção
    public void remove(int reg) {
        raiz = remove(raiz, reg);
    }

    private No remove(No no, int reg) {
        if (no == null) return null;

        if (reg < no.reg) {
            no.esq = remove(no.esq, reg);
        } else if (reg > no.reg) {
            no.dir = remove(no.dir, reg);
        } else {
            if (no.esq == null || no.dir == null) {
                no = (no.esq != null) ? no.esq : no.dir;
            } else {
                No sucessor = menorNo(no.dir);
                no.reg = sucessor.reg;
                no.dir = remove(no.dir, sucessor.reg);
            }
        }

        if (no == null) return null;

        atualizaAltura(no);
        return balanceia(no);
    }

    private No menorNo(No no) {
        while (no.esq != null) no = no.esq;
        return no;
    }

    // Balanceamento
    private void atualizaAltura(No no) {
        no.altura = 1 + Math.max(altura(no.esq), altura(no.dir));
    }

    private int altura(No no) {
        return (no == null) ? 0 : no.altura;
    }

    private int fatorBalanceamento(No no) {
        return (no == null) ? 0 : altura(no.esq) - altura(no.dir);
    }

    private No balanceia(No no) {
        int fb = fatorBalanceamento(no);

        if (fb > 1) {
            if (fatorBalanceamento(no.esq) < 0) {
                no.esq = rotacaoEsq(no.esq);
            }
            return rotacaoDir(no);
        }
        if (fb < -1) {
            if (fatorBalanceamento(no.dir) > 0) {
                no.dir = rotacaoDir(no.dir);
            }
            return rotacaoEsq(no);
        }
        return no;
    }

    private No rotacaoDir(No y) {
        No x = y.esq;
        No T2 = x.dir;
        x.dir = y;
        y.esq = T2;
        atualizaAltura(y);
        atualizaAltura(x);
        return x;
    }

    private No rotacaoEsq(No x) {
        No y = x.dir;
        No T2 = y.esq;
        y.esq = x;
        x.dir = T2;
        atualizaAltura(x);
        atualizaAltura(y);
        return y;
    }
}

