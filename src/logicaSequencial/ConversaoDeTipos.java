package logicaSequencial;

public class ConversaoDeTipos {
    public static void main(String[] args) {
        int numero = 10;
        double d = numero;
        System.out.println(d);
        //Perceba que foi feito uma conversão implicita, ou seja a variável d recebeu o valor da variável int numero.

        double d2 = 10.5;
        int num2 = (int) d2;
        System.out.println(num2);
        //Neste caso a conversdao é explicita, eu preciso informar o (int) na atribuição da minha variável num2.

        int a = 3;
        int b = 5;
        int soma = a * b;
        System.out.println(" Resultado: " + (a * b));
    }
}
