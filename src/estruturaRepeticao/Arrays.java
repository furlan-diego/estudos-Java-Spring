package estruturaRepeticao;

public class Arrays {
    public static void main(String[] args) {
    //Declaração de array
        int[] numeros = {10,20,30,50,1}; //Podemos inicializar na mesma linha de declaração
        String[] frutas;
        //Inicializar
        frutas = new String[]{"Maça", "Banana", "Laranja"}; // Também podemos inicializar usando o new

        //Podemos inicializar o array e a ordem que passos a posição dos elementos não importa, desde passe todos os elementos.
        double[] salarios = new double[5];
        salarios[3] = 500.00;
        salarios[1] = 200.00;
        salarios[0] = 150.00;
        salarios[2] = 25.00;
        salarios[4] = 100.00;

        //iteracao:
        for(int posicao = 0; posicao < salarios.length; posicao++) {
            System.out.println(salarios[posicao]);
        }
        //Nesse exemplo o for vai iterar sobre cada posicao, iniciando a posicao em 0,
        // posicao<salario.lenght -> é o temanho do nosso array que nesse caso é 5.
        //Entao vamos percorrer o nosso array até que a posicao encontre o tamanho maximo do nosso array.
    }


}

//estruturaRepeticao.Arrays são uma estrutura de dados que armazenam uma coleção de elementos de um mesmo tipo, em uma sequencia ordenada.
//É útil para armazenar um número fixo de elementos.
//O tamanho do Array é definido no momento de sua criação e não pode ser alterado.
//Todos os elementos de um array devem ser obrigatoriamente de um mesmo tipo.
//Os elementos sempre começam de 0, então se um array tem 5 emementos, eles vão de 0 a 4.

//Existem duas formas de inicializar um array:
// int[] numeros = {1,2,3,4,5};
// String[] frutas = {"Maça", "Banana", "Laranja"};
//ou
//