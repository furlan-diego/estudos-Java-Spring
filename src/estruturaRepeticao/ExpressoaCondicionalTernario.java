package estruturaRepeticao;

public class ExpressoaCondicionalTernario {

    public static void main(String[] args) {

        boolean temDinheiro = false;
        boolean temCartao = false;

//        if(temDinheiro && temCartao){
//            System.out.println("Pede comida chinesa e sorvete");
//        }
//        else if(temDinheiro || temCartao) {
//            System.out.println("Pede comida chinesa");
//        }
//        else {
//            System.out.println("Não pede nada");
//        }

        String mensagem = (temDinheiro) ? "Pede comida chinesa e sorvete" : "Come o que tem em casa";
        System.out.println(mensagem);
    }
}
// A operação ternaria, é uma forma diferente de implementar um if/else.
// Perceba que o if/else que está comentado é a mesma coisa que a operação ternaria.
// Onde o ponto de interrogação (?) representa o if e os dois pontos(:) representa o else

