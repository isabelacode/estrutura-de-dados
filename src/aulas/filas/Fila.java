
package aulas.filas;

import aulas.listas.ListaAPI;
import aulas.listas.VetorLista;

public class Fila implements FilaAPI {

    private ListaAPI elementos = new VetorLista();

    @Override
    public void insere(Object elemento) {
        elementos.adiciona(elemento);
    }

    @Override
    public boolean vazia() {
        return elementos.tamanho() == 0;
    }

    @Override
    public Object remove() {
        if (vazia()) {
            throw new IllegalArgumentException("Fila vazia");
        }

        return elementos.remove(0);
    }

    @Override
    public String toString() {
        String texto = "";

        for (int i = 0; i < elementos.tamanho(); i++) {
            texto += elementos.pega(i) + "\n";
        }

        return texto;
    }
}
