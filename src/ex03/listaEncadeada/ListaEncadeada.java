package ex03.listaEncadeada;

public class ListaEncadeada {
    private Celula primeiro;
    private Celula ultimo;

    public void adicionar(int valor) {
        Celula celula = new Celula();
        celula.setValor(valor);
        if (primeiro == null && ultimo == null) {
            primeiro = ultimo = celula;
        } else {
            ultimo.setProximo(celula);
            ultimo = celula;

        }
    }

    public void listaRegistroIndex() {
        listaRegistroIndexRec(primeiro, 0);
    }

    private Celula listaRegistroIndexRec(Celula celula, int pos) {
        if (celula.getProximo() == null) {
            System.out.println("Pos: " + pos + " - " + celula.getValor());
            return null;
        }
        System.out.println("Pos: " + pos + " - " + celula.getValor());
        return listaRegistroIndexRec(celula.getProximo(), pos += 1);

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
}
