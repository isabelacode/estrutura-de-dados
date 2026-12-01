package aulas.testes.filas;

import aulas.pilhas.Pilha;

public class TestaRemove {
    static void main() {
        Pilha p = new Pilha();
        p.insere("teste");
        p.insere(" teste 2");
        p.remove();
        System.out.println(p);
    }
}
