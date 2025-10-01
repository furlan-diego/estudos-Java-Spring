package heranca;

public class Cachorro extends Animal {

    public void latir(){
        System.out.println("O cachorro está latindo");
    }
}

//Quando usamos o extends Animal -> estamos herdando da classe pai(Animal) todos os metodos.
//Um dos benefícios é a reutilização de código. Perceba que não implementamos os metodos comer, beberAgua e dormir.


