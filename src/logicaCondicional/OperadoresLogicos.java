package logicaCondicional;

public class OperadoresLogicos {
    public static void main(String[] args) {

        boolean x = true;
        boolean y = false;

        System.out.println(x && y); // false, pois x é true e y é falso. No operador && ambos devem ser verdadeiros para retornar true.
        System.out.println(x || y); // true, pois no operador || apenas um dos elementos precisa ser verdadeiro.
        System.out.println(!x); // Não x é false, pq o x é verdadeiro e aqui estamos imprimindo um não x, que é falso.

    }
}
// Operadores logicos
