package ex05;

import java.util.Scanner;

import ex05.listaEncadeada.ListaEncadeada;

public class TestaListaEncadeada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEncadeada listaEncadeada = new ListaEncadeada();

        int pos, n;
        char esc = ' ';

        while (esc != 's') {
            System.out.println("Onde colocar o numero inicio (0) / fim (1)");
            pos = sc.nextInt();
            sc.nextLine();
            System.out.println("Qual númeor deseja colocar?");
            n = sc.nextInt();
            sc.nextLine();
            listaEncadeada.adicionar(n, pos);
            System.out.println("Lista: ");
            listaEncadeada.listaRegistros();
            System.out.println("Deseja sair?(S/N)");
            esc = sc.next().toLowerCase().charAt(0);

        }
        listaEncadeada.listaRegistros();

    }
}
