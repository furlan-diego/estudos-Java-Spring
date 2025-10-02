package etapaConstrucao;

public class PlantaDaCasa {

    //Atributos:
    int metragem;
    int numeroQuartos;
    int numeroBanheiros;
    String corDaCasa;
    String materialUtilizado;

    //Metodos: Podemos criara por exemplo o metodo construiur e o metodo pintar.
    public void construir() {
        System.out.println("A casa foi construida, suas características são: ");
        System.out.println("Metragem: " + metragem);
        System.out.println("Numero de Quartos: " + numeroQuartos);
        System.out.println("Numero de Banheiros: " + numeroBanheiros);
        System.out.println("Material: " + materialUtilizado);
    }

    public void pintar() {
        System.out.println("A casa foi pintada de: " + corDaCasa);
    }

    //Exemplo de paramentros no metodo. nesse exemplo queremos mudar a cor da pintura da casa, portanto passamos o parametro novaCor.
    public void mudarCorCasa(String novaCor) {
        corDaCasa = novaCor; // cordaCasa agora vai receber a co que for passada no parametro.
        pintar(); // Chamamos o metodo pintar e precisamos obrigatoriamente passar um valor para o parametro novaCor.
    }

    //Exemplo de Tipo de Retorno, modificador de acesso(public), tipo de retorno(int), nome do metodo(calcularMetragem)
    public int calcularMetragem() {
        return metragem * numeroBanheiros + numeroQuartos;
    }   //Precisamos passar o return, caso nao tenhamos nenhum retorno usamos o void, conforme metodo pintar acima.

    //Exmeplo de alteracao dos parametros.
    public void alterarCaracteristicas(int metros, int quartos, int banheiros, String matterial) {
        metragem = metros;
        numeroQuartos = quartos;
        numeroBanheiros = banheiros;
        materialUtilizado = matterial;

        construir(); //Chamamos o metodo construir
    }

    //Exemplo de como construir um novo objeto: LEMBRE-SE se for criar (instanciar) um novo objeto, precisa ser dentro de uma classe main.
    public static void main(String[] args) {
        PlantaDaCasa casaVizinho = new PlantaDaCasa();
        casaVizinho.metragem = 200;
        casaVizinho.materialUtilizado = "Alvenaria";
        casaVizinho.numeroBanheiros = 1;
        casaVizinho.numeroQuartos = 3;
        casaVizinho.corDaCasa = "Amarela";

        casaVizinho.construir();;
        casaVizinho.pintar();

    }

}

//Programação Orientada a Objetos.
//Um objeto é uma instancia de uma classe, em termos simples, um objeto é uma entidade que possui estado(atributos) e comportamentos(metodos)
//Estado: Representado pelos atributos(variaveis) do objeto.
//Comportamento: Representado pelos metodos(funcoes) do objeto.


/*CLASSES: Uma classe é uma estrutura que define um tipo de Objeto.
 * Ela pode conter atributos(variaveis) e metodos(funcoes) que descrevem e manipulam o objeto. */

/*INTERFACE: Uma interface é uma referencia a um conjunto de metodosque uma classe deve implementar.
 * Interfaces são usadas para garantir que diferentes classes implementem os mesmos metodos, promovendo a interoperabilidade.*/

/* PACOTES: Um pacote é um agrupamento de classes e interfaces relacionadas
 * ele ajuda a organizar o código e evita conflitos de nomes.
 * Pacotes também ajudam a ontrolar o acesso às classes e interfaces.*/