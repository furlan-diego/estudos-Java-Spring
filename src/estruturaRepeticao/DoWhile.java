package estruturaRepeticao;

public class DoWhile {
    public static void main(String[] args) {

        int contador = 0;

//        while (contador <= 5) {
//            System.out.println("Contador: " + contador);
//            contador++;
//        }
        do {
            System.out.println("Contador do estruturaRepeticao.While " + contador);
            contador++;
        } while (contador < 5);
    }
}
// O Do-estruturaRepeticao.While é uma estrutura repetitiva semelhante ao estruturaRepeticao.While,
// mas garante que o bloco de código seja executado pelo menos uma vez, pois a condição é veificada no final do loop.
//do-whie condição no final