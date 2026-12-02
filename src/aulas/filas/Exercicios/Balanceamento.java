package aulas.filas.Exercicios;

import aulas.filas.FilaCircular;

import java.util.Scanner;

public class Balanceamento {
    public static boolean formacao(String entrada){
        FilaCircular fila = new FilaCircular();for(int i = 0; i< entrada.length(); i++){
            char c = entrada.charAt(i);

            if (c == '(' || c == '[') {
                fila.insere(c);
            }
            else if (c == ')' || c == ']') {
                if (fila.vazia()){
                    return false;
                }
                char primeiro = (char) fila.remove();

                if(c == ')' && primeiro != '('){
                    return false;
                }
                else if(c == ']' && primeiro != '['){
                    return false;
                }
            }
        }
        return fila.vazia();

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
