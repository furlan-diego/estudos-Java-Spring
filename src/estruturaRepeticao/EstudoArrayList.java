package estruturaRepeticao;

import java.util.ArrayList;
import java.util.List;

//Para usar coleçao precisamos importar o java.util.

public class EstudoArrayList {
    public static void main(String[] args) {

        List<String> listaDeCompras = new ArrayList<>();
        listaDeCompras.add("Mamão");
        listaDeCompras.add("Sabão em pó");
        listaDeCompras.add("Macarrão");

        //Podemos adicionar mais itens a minha lista de compras
        listaDeCompras.add(1,"Banana");

        //Podemos iterar a nossa lista de compras
        for (String item : listaDeCompras){
            System.out.println(item);
        }

        //Podemos buscar a posição dentro de nossa lista de compras
        String item = listaDeCompras.get(3);
        System.out.println("Na posição 3 eu tenho: " + item);

        //Podemos remover algum item
        listaDeCompras.remove("Sabão em pó");

        for (String item2 : listaDeCompras){
            System.out.println(item2);
        }

        //Podemos verificar se a nossa lista está vazia.
        boolean eVazia = listaDeCompras.isEmpty();
        System.out.println("A lista está vazia? " + eVazia);

        //Podemos verificar o tamanho dfa nossa lista de compras
        int tamanho = listaDeCompras.size();
        System.out.println("O tamanho da lista é: " + tamanho);

        //Podemos verificar se um elemento existe na lista.
        boolean contem = listaDeCompras.contains("Arroz");
        System.out.println("A lista contem arroz? " + contem);


//        //Podemos limpar nossa lista de compras
//        listaDeCompras.clear();
//        System.out.println("A lista de compras está vazia? " + listaDeCompras.isEmpty());

        //Podemos usar o forEach, funciona assim: Pega nossa listaDeCompras(objeto)
        // e para cada um dos itens dela(que estamos chamando agora de produto) e imprima eles.
        listaDeCompras.forEach(produto -> System.out.println(produto));
    }
}








//As coleções tbm são estruturas de dados que permitem armazenar mais de 1 elementos,
// buscar e manipular grupos de objetosde forma mais flexivel do que arrays.

//Uma das estruturas das coleções são as listas.
// Uma lista em Java é uma coleçcao ordenada que permite elementos duplicados.

//A interface List estende a interface Collection e fornece métodos adicionais
// para inserir, acessar, remover e iterar elementos de maneira mais controlada.

//Tipo mais comum de lista:
//ArrayList: Implementação de lista baseada em arrays dinamicos.
//Funcionalidades: