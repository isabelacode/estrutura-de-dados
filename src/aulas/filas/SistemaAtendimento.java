
package aulas.filas;

import java.util.Scanner;

public class SistemaAtendimento {

    public static void main(String[] args) {

        FilaAPI fila = new Fila();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n----- Menu ----");
            System.out.println("1 - Adicionar cliente");
            System.out.println("2 - Atender próximo cliente");
            System.out.println("3 - Exibir fila de espera");
            System.out.println("4 - Sair");

            System.out.print("Digite uma opção: ");
            int entrada = sc.nextInt();
            sc.nextLine();

            if (entrada == 1) {
                System.out.print("Digite o CPF: ");
                String cpf = sc.nextLine();

                System.out.print("Digite o nome: ");
                String nome = sc.nextLine();

                System.out.print("Digite a idade: ");
                int idade = sc.nextInt();
                sc.nextLine();

                Cliente cliente = new Cliente(cpf, nome, idade);
                fila.insere(cliente);

                System.out.println("Cliente adicionado com sucesso!");

            } else if (entrada == 2) {

                if (fila.vazia()) {
                    System.out.println("Não há clientes para atender.");
                } else {
                    Cliente cliente = (Cliente) fila.remove();
                    System.out.println("Cliente atendido: " + cliente.getNome());
                }

            } else if (entrada == 3) {

                if (fila.vazia()) {
                    System.out.println("Não há clientes na fila.");
                } else {
                    System.out.println("----- Fila de espera -----");
                    System.out.println(fila);
                }

            } else if (entrada == 4) {
                System.out.println("Encerrando o sistema...");
                break;

            } else {
                System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
