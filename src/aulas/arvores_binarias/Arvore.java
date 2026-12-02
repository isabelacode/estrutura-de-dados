package aulas.arvores_binarias;
public class Arvore {

    private No raiz;

    public No getRaiz() {
        return raiz;
    }

    public void percorreERD() {
        percorreERD(raiz);
    }

    public void percorreERD(No no) {
        if (no != null) {
            percorreERD(no.getEsq());
            System.out.println(no.getConteudo());
            percorreERD(no.getDir());
        }
    }

    public void insereOrdemCrescente(int valor) {
        raiz = insereOrdemCrescente(raiz, valor);
    }

    private No insereOrdemCrescente(No no, int valor) {

        if (no == null) {
            return new No(valor);
        }

        if (valor < no.getConteudo()) {
            no.setEsq(insereOrdemCrescente(no.getEsq(), valor));
        } else {
            no.setDir(insereOrdemCrescente(no.getDir(), valor));
        }

        return no;
    }
}