package aulas.pilhas.testes;

import aulas.pilhas.Pilha;
import aulas.pilhas.PilhaAPI;

public class TesteEmpiilhaDesempilha {
    static void main() {
        PilhaAPI pilha = new Pilha();
        System.out.println(pilha.vazia());
        pilha.insere("parafuso");
        pilha.insere("haste");
        pilha.insere("helice");
        String peca = (String) pilha.remove();
        System.out.println(peca);
    }
}
