package ex01.lista_encadeada_professores;

public class Celula {
    private Professor valor;
    private Celula proximo;

    public Professor getValor() {
        return valor;
    }

    public Celula getProximo() {
        return proximo;
    }

    public void setProximo(Celula proximo) {
        this.proximo = proximo;
    }

    public void setValor(Professor valor) {
        this.valor = valor;
    }

}
