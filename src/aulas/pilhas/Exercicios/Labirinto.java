
package aulas.pilhas.Exercicios;

import aulas.pilhas.Pilha;
import aulas.pilhas.PilhaAPI;

public class Labirinto {

    static class Posicao {
        int linha;
        int coluna;

        public Posicao(int linha, int coluna) {
            this.linha = linha;
            this.coluna = coluna;
        }
    }

    public static boolean escapar(char[][] labirinto) {

        PilhaAPI pilha = new Pilha();

        int linhas = labirinto.length;
        int colunas = labirinto[0].length;

        boolean[][] visitado = new boolean[linhas][colunas];

        int inicioLinha = -1;
        int inicioColuna = -1;

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                if (labirinto[i][j] == 'E') {
                    inicioLinha = i;
                    inicioColuna = j;
                }
            }
        }

        if (inicioLinha == -1) {
            return false;
        }

        pilha.insere(new Posicao(inicioLinha, inicioColuna));
        visitado[inicioLinha][inicioColuna] = true;

        int[] dl = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        while (!pilha.vazia()) {

            Posicao atual = (Posicao) pilha.remove();

            int l = atual.linha;
            int c = atual.coluna;

            if (labirinto[l][c] == 'S') {
                return true;
            }

            for (int i = 0; i < 4; i++) {

                int novaLinha = l + dl[i];
                int novaColuna = c + dc[i];

                if (novaLinha >= 0 && novaLinha < linhas &&
                        novaColuna >= 0 && novaColuna < colunas &&
                        !visitado[novaLinha][novaColuna] &&
                        labirinto[novaLinha][novaColuna] != '#') {

                    visitado[novaLinha][novaColuna] = true;

                    pilha.insere(
                            new Posicao(novaLinha, novaColuna)
                    );
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        char[][] labirinto = {
                {'E', '#', '#', '#', '#'},
                {'.', '.', '.', '#', '#'},
                {'#', '#', '.', '.', '#'},
                {'#', '.', '.', '.', 'S'},
                {'#', '#', '#', '#', '#'}
        };

        if (escapar(labirinto)) {
            System.out.println("O Minotauro conseguiu escapar!");
        } else {
            System.out.println("Não existe saída!");
        }
    }
}
