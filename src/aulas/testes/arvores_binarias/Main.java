package aulas.testes.arvores_binarias;

import aulas.arvores_binarias.Arvore;

public class Main {
    public static void main(String[] args) {
        Arvore arvore = new Arvore();
        arvore.insereOrdemCrescente(10);
        arvore.insereOrdemCrescente(30);
        arvore.insereOrdemCrescente(5);
        arvore.insereOrdemCrescente(20);
        arvore.insereOrdemCrescente(10);

        arvore.percorreERD();
    }
}