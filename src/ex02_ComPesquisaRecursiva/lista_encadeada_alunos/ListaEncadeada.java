package ex02_ComPesquisaRecursiva.lista_encadeada_alunos;

public class ListaEncadeada {
    private Celula primeiro;
    private Celula ultimo;
    private Celula posicaoAtual;

    // ADD
    public void adicionar(Aluno valor) {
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

    // REMOVER
    public void remover() {
        if (primeiro.getProximo() != null) {
            Celula celula = this.recuperarPenultimo(this.primeiro);
            ultimo = celula;
            celula.setProximo(null);
        } else {
            primeiro = ultimo = null;
        }
    }

    // RECUPERA PENULTIMO
    private Celula recuperarPenultimo(Celula celula) {
        if (celula.getProximo().equals(ultimo)) {
            return celula;

        }
        return recuperarPenultimo(celula.getProximo());

    }

    // VERIFICA SE TEM PROXIMO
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

    // PESQUISA ALUNO POR MATRICULA
    public Aluno pesquisarAluno(Integer matricula) {
        return pesquisarAlunoRec(matricula, primeiro);
    }

    private Aluno pesquisarAlunoRec(Integer matricula, Celula celula) {

        if (celula == null) {
            return null;
        }

        if (celula.getValor().getMatricula().equals(matricula)) {
            return celula.getValor();
        }
        return pesquisarAlunoRec(matricula, celula.getProximo());
    }

    // LISTA REGISTROS
    public void listaRegistros() {
        listaRegistrosRecursivo(primeiro);
    }

    private void listaRegistrosRecursivo(Celula celula) {
        if (celula == null) {
            return;
        }
        System.out.println(celula.getValor());
        listaRegistrosRecursivo(celula.getProximo());
    }

    // ORDENA EM ORDEM ALFABETICA
    public void ordemAlfabetica() {
        if (primeiro == null || primeiro.getProximo() == null)
            return;
        ordemAlfabeticaRec(primeiro);
    }

    private void ordemAlfabeticaRec(Celula inicio) {
        boolean trocou = false;
        Celula atual = inicio;
        while (atual.getProximo() != null) {
            Aluno aluno1 = atual.getValor();
            Aluno aluno2 = atual.getProximo().getValor();

            if (aluno1.getNome().compareToIgnoreCase(aluno2.getNome()) > 0) {
                atual.setValor(aluno2);
                atual.getProximo().setValor(aluno1);
                trocou = true;
            }
            atual = atual.getProximo();

        }
        if (trocou) {
            ordemAlfabeticaRec(primeiro);
        }
    }
}
