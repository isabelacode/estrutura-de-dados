package aulas.testes.filas;

import aulas.pilhas.Pilha;

public class TestaInsere {
    static void main() {
        Pilha p = new Pilha();
        p.insere("teste");
        p.insere(" teste 2");
        System.out.println(p);
    }
}
