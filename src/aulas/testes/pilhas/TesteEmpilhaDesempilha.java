package aulas.testes.pilhas;

import aulas.pilhas.Pilha;
import aulas.pilhas.PilhaAPI;

public class TesteEmpilhaDesempilha {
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
