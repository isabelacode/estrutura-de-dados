package aulas.pilhas.Exercicios;

import aulas.pilhas.Pilha;
import aulas.pilhas.PilhaAPI;

import java.util.Scanner;

public class Criptografia {
    public static String criptografa(String entrada){
        PilhaAPI pilha = new Pilha();
        String[] palavras = entrada.split(" ");

        for (String palavra : palavras) {
            for (int i = palavra.length() - 1; i >= 0; i--) {
                char c = palavra.charAt(i);
                pilha.insere(c);
            }
            pilha.insere(" ");
        }
        return pilha.toString();
    }

    public static String descriptografa(String entrada){
        PilhaAPI pilha = new Pilha();
        String[] palavras = entrada.split(" ");
        for (String palavra : palavras) {
            for (int i = 0; i < palavra.length() ; i++) {
                char c = palavra.charAt(i);
                pilha.insere(c);
            }
            pilha.insere(" ");
        }
        return pilha.toString();

    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma frase: ");
        String entrada = sc.nextLine();

        System.out.println((criptografa(entrada)));
        System.out.println((descriptografa(entrada)));


    }
}
