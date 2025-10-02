package etapaConstrucao;

public class Casa {
    public static void main(String[] args) {

        //Criando o objeto: Neste exemplo o objeto é a casa.
        PlantaCasa casa = new PlantaCasa();

        //Inicializando os atributos(variáveis) do objeto:
        casa.numeroBanheiros = 2;
        casa.numeroQuartos = 3;
        casa.metragem = 70;
        casa.materialUtilizado = "Tojolo";
        casa.corDaCasa = "Cinza";

        //Chamando a nossa funcao (metodo) construir e pintar. Perceba que chamamos na ordem, primeiro construimos a casa e depois pintamos.
        casa.construir();

        casa.pintar();

        // Exemplo de mudanca de cor da casa
        casa.mudarCorCasa("Branco");

        //Exemplo de tipo de retorno
        int resultado = casa.calcularMetragem();
        System.out.println("Resultado: " + resultado);

        casa.alterarCaracteristicas(100, 2, 2, "madeira");

    }
}

//Para falar sobre metodos criei duas classes etapaConstrucao.PlantaDaCasa e etapaConstrucao.Casa. Os exemplos podem ser vistos nas duas classes.

//Metodos ou funcoes são blocos de codigos que realizam uma tarefa especifica e que podem ser reutilizados em diferentes partes do programa.

//Metodo: Termo usado em POO(como Java) que se refere a funcoes associadas a uma classe ou objeto.

/*Sintaxe de definicao de Metodos:
 * [modificador de acesso] [tipo de retorno] [nome do metodo] ([parametros]) {}
 */

/*MODIFICADORES DE ACESSO:
 * public -> Acessivel de qualquer lugar do codigo, ou seja qualquer classe ou objeto dentro do codigo.
 * private -> Acessivel apenas dentro da classe onde foi declarado,
 * protected -> Acessivel dentro do mesmo pacote ou subclasses.*/

/*COMO NOMEAR METODOS:
 * Nomear metodos de forma clara e descritiva é importante para legibilidade do codigo.Algumas boas práticas incluem:
 * Usar verbos que descrevem a acao do metodo, exemplo: calcular, obter, exibir.
 * Usar formato CamelCase. acelerarCarro, pintarCasa.
 */

/*TIPOS DE RETORNO:
 *O tipo de retorno define o tipo de dado que o metodo devolverá.(int,String,double,Objeto) ex: calcular() return resultado
 * Se o metodo nao retornar valor nenhum, usamos void.  */

/*PARAMETROS DO METODO
 * Os parametros são variaveis que passamos para ao metodo. Eles são definidos dentro dos () após o nome do metodo.
 */
