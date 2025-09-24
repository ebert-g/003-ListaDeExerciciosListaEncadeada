package ex02_ComPesquisaRecursiva.lista_encadeada_alunos;

public class Celula {
    private Aluno valor;
    private Celula proximo;

    public Aluno getValor() {
        return valor;
    }

    public void setValor(Aluno valor) {
        this.valor = valor;
    }

    public Celula getProximo() {
        return proximo;
    }

    public void setProximo(Celula proximo) {
        this.proximo = proximo;
    }

}
