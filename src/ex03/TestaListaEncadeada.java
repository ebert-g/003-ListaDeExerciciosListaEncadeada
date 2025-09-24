package ex03;

import java.util.Random;

import ex03.listaEncadeada.ListaEncadeada;

public class TestaListaEncadeada {
    public static void main(String[] args) {
        TestaListaEncadeada testaListaEncadeada = new TestaListaEncadeada();
        ListaEncadeada listaEncadeada = new ListaEncadeada();

        testaListaEncadeada.addInteiro(listaEncadeada);
        // Mostra a lista:
        System.out.println("lista: ");
        listaEncadeada.listaRegistros();

        //Mostra lista com index

        System.out.println("Lista com index");
        listaEncadeada.listaRegistroIndex();

    }

    public void addInteiro(ListaEncadeada listaEncadeada) {
        Random rand = new Random();
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        listaEncadeada.adicionar(rand.nextInt(100));
        

    }

}
