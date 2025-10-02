package associacao;

public class Carro {
    //Atributo do tipo Motor
    private Motor motor;

    public Carro(Motor motor) {
        this.motor = motor;
    }

    public Carro(int cilindradas) {
        this.motor = new Motor(cilindradas);    //Inicializamos a nosso objeto motor dentro da nossa classe carro e atribuimos o tipo Motor como atributo da nossa classe Carro.
    }

    //Expondo nosso motor com metodos getter e setter.
    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public void mostrarCilindradas(){
        System.out.println("Carro com motor de: " + motor.getCilindradas() + " cilindradas");
    }

}

//Composição e Agregação em Orientação a Objetos.
/* Ambas são fomas de "associação" onde um objeto contém outo objeto, mas há diferenças sutis entre elas.
Composição -> É uma relação forte entre duas classe onde uma classe contem uma instancia de outra classe como um de seus atibutos.
A vida do objeto contido está diretamente ligado à vida do objeto que o contem
Se o objeto que contém for destruido, o objeto contido também será destruido.
Isso significa que a composição representa uma relação "parte-todo", onde o ciclo de vida dos objetos é dependente.*/
//Ex: Não existe carro sem motor, porntanto se o motor for destruido o carro tbm será destruido ou deixará de existir.


/*Agregação -> É uma relação mais fraca onde uma classe contém uma referencia a outra classe,
mas o ciclo de vida dos objetos não está estritamente ligado.
 Em outras palavras, o objeto contido pode existir independentemente do objeto que o contem.
 isso representa uma "associação" onde a parte pode existir sem o todo.

ex: Temos uma classe Departamento e uma classe Funcionarios, se ligarmos essas duas classes poderemos saber onde um funcionario está alocado
porém essas duas classes funcionam independente da outra.                                                                    */