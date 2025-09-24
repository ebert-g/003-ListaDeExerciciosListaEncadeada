package ex01.lista_encadeada_professores;

public class ListaEncadeada {
    private Celula primeiro;
    private Celula ultimo;
    private Celula posicaoAtual;

    public void adicionar(Professor valor) {
        Celula celula = new Celula();
        celula.setValor(valor);
        if (primeiro == null && ultimo == null) {
            primeiro = celula;
            ultimo = celula;
        } else {
            ultimo.setProximo(celula);
            ultimo = celula;
        }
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

    private Celula recuperarPenultimo(Celula celula) {
        if (celula.getProximo().equals(ultimo)) {
            return celula;
        }
        return recuperarPenultimo(celula.getProximo());
    }

    public void remover() {
        if (primeiro.getProximo() != null) {
            Celula celula = this.recuperarPenultimo(this.primeiro);
            ultimo = celula;
            celula.setProximo(null);
        } else {
            primeiro = ultimo = null;
        }
    }

    public Celula getPosicaoAtual() {
        return posicaoAtual;
    }

    public Integer verificaTamanho() {
        if (!temProximo()) {
            return 0;
        }
        return 1 + verificaTamanho();
    }

    public Boolean verificaVazia() {
        return primeiro == null ? true : false;
    }

    public void apagaLista() {
        if (verificaVazia()) {
            return;
        }
        remover();
        apagaLista();
    }

    public void listaRegistros() {
        listaRegistrosRecursivo(primeiro);
    }

    private void listaRegistrosRecursivo(Celula celula) {
        if (celula == null) {
            return;
        }
        System.out.println(celula.getValor().getNome());
        listaRegistrosRecursivo(celula.getProximo());
    }
}
