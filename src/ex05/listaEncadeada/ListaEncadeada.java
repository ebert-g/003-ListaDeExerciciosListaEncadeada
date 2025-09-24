package ex05.listaEncadeada;

public class ListaEncadeada {
    private Celula primeiro;
    private Celula ultimo;
    private Celula posicaoAtual;

    public Celula getPosicaoAtual() {
        return posicaoAtual;
    }

    // LISTA REGISTROS
    public void listaRegistros() {
        listaRegistrosRecursivo(primeiro);
    }

    private void listaRegistrosRecursivo(Celula celula) {
        if (celula == null) {
            System.out.println();
            return;
        }
        System.out.print(celula.getValor() + " ");
        listaRegistrosRecursivo(celula.getProximo());
    }

    public void adicionar(int valor, int pos) {
        Celula celula = new Celula();
        celula.setValor(valor);
        if (verificaTamanho() >= 7) {
            System.out.println("Lista CHEIA!");
            return;
        }
        if (primeiro == null && ultimo == null) {
            primeiro = celula;
            ultimo = celula;
        } else {
            if (pos == 1) {
                ultimo.setProximo(celula);
                ultimo = celula;
            } else {
                celula.setProximo(primeiro);
                primeiro = celula;
            }

        }

    }

    public int verificaTamanho() {
        return verificaTamanhoRec(primeiro);
    }

    private int verificaTamanhoRec(Celula celula) {
        if (celula == null) {
            return 0;
        }
        return 1 + verificaTamanhoRec(celula.getProximo());
    }

    public boolean temProximo() {
        if (primeiro == null) {
            return false;
        } else if (posicaoAtual == null) {
            posicaoAtual = primeiro;
            return true;
        } else {
            boolean temProximo = posicaoAtual.getProximo() != null ? true : false;
            posicaoAtual = posicaoAtual.getProximo();
            return temProximo;
        }
    }
}
