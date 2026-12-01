package aulas.pilhas.Exercicios;


import aulas.pilhas.Pilha;
import aulas.pilhas.PilhaAPI;

import java.util.Scanner;

public class Balanceamento {
    public static boolean formacao(String entrada){
        PilhaAPI pilha = new Pilha();
        for(int i = 0; i< entrada.length(); i++){
            char c = entrada.charAt(i);

            if (c == '(' || c == '[') {
                pilha.insere(c);
            }
            else if (c == ')' || c == ']') {
                if (pilha.vazia()){
                    return false;
                }
                char topo = (char) pilha.remove();

                if(c == ')' && topo != '('){
                    return false;
                }
                else if(c == ']' && topo != '['){
                    return false;
                }
           }
        }
        return pilha.vazia();
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma sequencia: ");
        String entrada = sc.nextLine();

        if(formacao(entrada)){
            System.out.println("Bem formada!");
        } else{
            System.out.println("Mal formada!");
        }

    }

}
