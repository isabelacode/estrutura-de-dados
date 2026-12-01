package aulas.testes.filas;

import aulas.pilhas.Pilha;

public class TestaVazia {
    static void main() {
        Pilha p = new Pilha();
        p.insere("teste");
        System.out.println(p.vazia());
        p.remove();
        System.out.println(p.vazia());
    }
}
