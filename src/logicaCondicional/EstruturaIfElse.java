package logicaCondicional;

import java.util.Scanner;

public class EstruturaIfElse {
    public static void main(String[] args) {

        int idade;
        boolean podeDirigir;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Infome sua idade: ");
        idade = scanner.nextInt();

        if (idade >= 18) {
            System.out.println("Você pode dirigir!");;
        } else {
            System.out.println("Você não pode dirigir!");
        }
        // Nete exemplo, Se idade for maior ou igual a 18: Pode dirigir. Senão, voce não pode dirigir.
        // A condição if/else funciona da seguinte forma. Primeiro verifica-se a condição if,
        // se ela for verdadeira imprime o resultado, senão pula para o bloco do else.



//        boolean estaChovendo = true;
//
//        if(!estaChovendo){
//            System.out.println("Passear");
//        } else {
//            System.out.println("Ficar em casa");
//        }
        //Neste exemplo, Se NÃO estiver chovendo: Passear
        //Senão, ou seja Se estiver chovendo: Ficar em casa.


//        boolean temDinheiro = false;
//        boolean temCartao = false;
//
//        if(temDinheiro && temCartao){
//            System.out.println("Pede comida chinesa e sorvete");
//        }
//        else if(temDinheiro || temCartao) {
//            System.out.println("Pede comida chinesa");
//        }
//        else {
//            System.out.println("Não pede nada");
//        }
        // Neste exemplo, usamos operadores lógicos. SE temos catao e(&&) temos dinheiro, pedimos comida e sorvete,
        //Senão Se temos cartao ou(||) dinheiro, pedimos comida chinesa somente.
        //Senão temons nem cartao nem dinhiro, ou seja as duas condições são falsas, não pedimos nada.
    }
}



