package ex01;

import ex01.lista_encadeada_professores.ListaEncadeada;
import ex01.lista_encadeada_professores.Professor;

public class TestaListaEncadeada {
    public static void main(String[] args) {
        TestaListaEncadeada testaListaEncadeada = new TestaListaEncadeada();
        ListaEncadeada listaEncadeada = new ListaEncadeada();

        // Testa add
        testaListaEncadeada.addProfessor(listaEncadeada);
        System.out.println("Professores adicionados");

        // Mostra Professores
        System.out.println("Lista de professores: ");
        listaEncadeada.listaRegistros();

        // Remove
        System.out.println("REMOVE: ");
        // listaEncadeada.remover();
        // listaEncadeada.remover();
        listaEncadeada.listaRegistros();

        // Verifica tamanho
        System.out.println("TAMANHO: ");
        System.out.println(listaEncadeada.verificaTamanho());

        // VERIFICA SE ESTA VAZIA
        System.out.println("Está vazia? :");
        System.out.println(listaEncadeada.verificaVazia());

        // APAGA LISTA
        System.out.println("APAGA LISTA: ");
        listaEncadeada.apagaLista();
        System.out.println(
                listaEncadeada.verificaVazia() ? "TUDO LIMPO" : "NÃO APAGOU");
    }

    public void addProfessor(ListaEncadeada listaEncadeada) {
        Professor professor1 = new Professor("Angela");
        Professor professor2 = new Professor("Marco");
        listaEncadeada.adicionar(professor1);
        listaEncadeada.adicionar(professor2);
    }

}
