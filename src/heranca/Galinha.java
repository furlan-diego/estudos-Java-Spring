package heranca;

public class Galinha extends Animal {

    public void ciscar(){
        System.out.println("A galinha está ciscando");
    }
}

//Quando usamos o extends Animal -> estamos herdando da classe pai(Animal) todos os metodos.
//Um dos benefícios é a reutilização de código. Perceba que não implementamos os metodos comer, beberAgua e dormir.
