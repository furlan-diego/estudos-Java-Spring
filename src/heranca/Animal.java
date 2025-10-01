package heranca;

public class Animal  {

    public void comer(String alimento){
        System.out.println("O animal está comendo " + alimento);
    }

    public void dormir(){
        System.out.println("O animal está dormindo ");
    }

    public void beberAgua(){
        System.out.println("O animal está bebendo água " );
    }
}

/* Neste exemplo, criamos 3 metodos(comer, beber, dormir) estes comportamentes são comuns entre os animais, ou seja,
todos animais, cachorro, gato, galinha ou qualquer outro animal comem, bebem agua e dormem */

//Herança: Quando extendermos a classe pai(Animal) às classes filhas(Galinha e Cachorro) elas herdarão os metodos.





//Herança:
/* Permite que uma classe herde atributos e metodos de outra classe, promovendo a reutilização de código.
Reduz a duplicacão de codigo e melhora a organização.
Representado pela palavra extends

Estabelecer uma relação de "é um(a)" (is-a) entre classes. (ou seja o cachorro é um animal, a galinha é um animal, etc)

Uma classe filha (subclasse) herda os metodos e atributos da classe pai(superclasse).

Ex: Classe pai - heranca.Animal (comportamente comum de animal: comer, dormir, beber agua)
Classe filha - cachorro (Podemos usar a herança para extender todos os métodos da classe pai)
heranca.Cachorro é um heranca.Animal

Uma classe só pode herdar de uma única classe(herança simples)
*/


/*
Diferença para classes de interface - implements
A classe obrigatoriamente se compromete a implementar todos os metodos declarados na interface.
Ainda que seja poss~ivel escolher quais metodos deseja implementar.

Uma classe pode implementar multiplas interfaces, o que permite a simulaçcao de herança multipla em Java.
Relacionamento "pode fazer"

Ex: Interface Voa
    Interface Nada

Classe filha - Pato
Pato pode nadar e voar
*/