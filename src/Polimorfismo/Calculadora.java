package Polimorfismo;

public class Calculadora {

    public static int somar(int a, int b) {
        return a + b;

    }

    public static double somar(double a, double b) {
        return a + b;

    }

    public static Integer somar(Integer a, Integer b, Integer c) {
        return a + b + c;
    }


}


//Polimorfismo: o termos polimorfismo vem do grego e significa "muitas formas"
/* Em programação, polimorfismo que um unico nome de (metodo) possa se referir a diferentes comportamentos dependendo do objeto que o chama.

Existem dois tipos principais de polimorfismo em Java:
- Polimorfismo de Compilação (sobrecarga de Metodos) -> quando o codigo verifica se nossa sintaxe está ok e já vai transformando em linguagem de máquina
- Polimorfismo de Tempo de Execução (Sobrescrita de Metodos) -> quando nosso código já está sendo executado pois já foi feita toda a verificação.
*/

/* Polimorfismo de Compilação -> ocorre quando você define multiplos métodos com o mesmo nome,
 mas com diferentes assinaturas(diferente número ou tipo de paramentros) na mesma classe.
*/
