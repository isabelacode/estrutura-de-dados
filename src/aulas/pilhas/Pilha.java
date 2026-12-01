package aulas.pilhas;

import aulas.listas.ListaAPI;
import aulas.listas.VetorLista;

public class Pilha implements PilhaAPI{
    private ListaAPI elementos = new VetorLista();

    @Override
    public void insere(Object elem) {
        elementos.adiciona(elem);
    }

    @Override
    public boolean vazia() {
        return elementos.tamanho()==0;
    }

    @Override
    public Object remove() {
        if(vazia()){
            throw new IllegalArgumentException("Pilha vazia");
        }
        return elementos.remove(elementos.tamanho()-1);
    }
    public String toString() {
        String texto = "";

        for (int i = 0; i < elementos.tamanho(); i++) {
            texto += elementos.pega(i);
        }

        return texto;
    }
}

