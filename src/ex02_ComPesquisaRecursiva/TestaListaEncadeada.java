package ex02_ComPesquisaRecursiva;

import ex02_ComPesquisaRecursiva.lista_encadeada_alunos.Aluno;
import ex02_ComPesquisaRecursiva.lista_encadeada_alunos.ListaEncadeada;

public class TestaListaEncadeada {
    public static void main(String[] args) {
        TestaListaEncadeada testaListaEncadeada = new TestaListaEncadeada();
        ListaEncadeada listaEncadeada = new ListaEncadeada();

        // Testa add
        testaListaEncadeada.addAluno(listaEncadeada);
        System.out.println("Alunos adicionados");

        // Mostra Professores
        System.out.println("Lista de alunos: ");
        listaEncadeada.listaRegistros();

        // Remover
        System.out.println("REMOVE: ");
        // listaEncadeada.remover();
        // listaEncadeada.listaRegistros();

        // Pesquisar por metricula
        System.out.println("PESQUISA: ");
        System.out.println(listaEncadeada.pesquisarAluno(12345));

        // ORDENA EM ALF
        listaEncadeada.ordemAlfabetica();
        System.out.println("lista ordenada com sucesso!");
        listaEncadeada.listaRegistros();

    }

    public void addAluno(ListaEncadeada listaEncadeada) {
        Aluno aluno1 = new Aluno("Pedro", 56789);
        Aluno aluno2 = new Aluno("Bianca", 54321);
        Aluno aluno3 = new Aluno("Alberto", 98765);
        Aluno aluno4 = new Aluno("Erick", 12345);

        listaEncadeada.adicionar(aluno1);
        listaEncadeada.adicionar(aluno2);
        listaEncadeada.adicionar(aluno3);
        listaEncadeada.adicionar(aluno4);

    }

}
