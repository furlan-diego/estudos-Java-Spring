package logicaSequencial;

import java.util.Scanner;

public class EntradaESaidaDeDados {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá, digite o seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Nome: " + nome);

        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();
        System.out.println("Idade: " + idade);

        System.out.println("Digite se vc está empregado ou não: sim(true) ou não(false)");
        boolean empregado = scanner.nextBoolean();
        System.out.println("Olá, sou " + nome + " tenho " + idade + "anos. E estou empregado " + empregado + " .");
    }
}
