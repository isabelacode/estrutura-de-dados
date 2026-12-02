package aulas.filas;

public class FilaCircular implements FilaAPI {
    private Object[] elementos = new Object[10];
    private int inicio = 0;
    private int fim = 0;
    private int total = 0;

    @Override
    public void insere(Object elemento) {
        if(total == elementos.length){
            aumentaCapacidade();
        }
        elementos[fim] = elemento;
        fim = (fim+1) % elementos.length;
        total++;
    }

    @Override
    public boolean vazia() {
        if(total>0){
            return false;
        }
        return true;
    }

    @Override
    public Object remove() {
        if (total == 0){
            throw new IllegalArgumentException("Fila vazia");
        }
        Object removido = elementos[inicio];
        elementos[inicio]= null;
        inicio = (inicio + 1) % elementos.length;
        total--;
        return removido;
    }
    private void aumentaCapacidade() {
        Object[] novo = new Object[elementos.length * 2];

        for (int i = 0; i < total; i++) {
            novo[i] = elementos[(inicio + i) % elementos.length];
        }

        elementos = novo;
        inicio = 0;
        fim = total;
    }
}
