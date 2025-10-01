package ContaBancaria;

public class ContaBancaria {
    //Atributos privados:
    private String titular;
    private double saldo;

    //Getter e Setter - Métodos padrões para acessar e modifica os atributos.
    //Metodo para obter o titular
    public String getTitular() {
        return titular;
    }

    //Metodo para modificar o titular
    public void setTitular(String titular) {
        this.titular = titular;
    } //O this é uma palavra chave usada para se referenciar ao atributo.


    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Construtor com atributos: Usado para inicializar os objetos da classe.
    //public pois pode ser acessado em qualquer lugar, passo o nome da classe Contabancaia e passo os atributos dentro dos ()
    //Novamente uso o this para referenciar os atributos. Onde o titular e saldo são iguais aos atributos.
    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    //construtor sem atributos

    public ContaBancaria() {
    }

    //construtor com 1 atributo
    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }

    //Construtor que inicializa a conta bancaria com o slado 0.
    // Sempre que abrirmos a nossa conta, o saldo será 0, depois podemos modificar atraves do setSaldo
    public ContaBancaria(String titular){
        this.titular = titular;
        this.saldo = 0.0;
    }

}

//PILARES DO POO
//Encapsulamento - Herança - Polimorfismo - Abstração.//
/*
Encapsulamento: Restringe o acesso a alguns dos componentes da classe(metodos e atributos),
geralmente tornando-os privado, e fornecendo meodos publicos para acessa-los e modifica-los.
Isso ajuda a proteger os dados internos do objeto e promove integridade e segurança.

Benefícios do Encapsulamento:
- Proteção dos dados: Impede que os dados sejam alterados diretamente DE FORA DA CLASSE evitandos modificações indevidas
e garantindo que os dados sejam acessados e modificados de forma controlada.
- Ocultacao de Informacao: Esconde os detalhes internos da implementacao da classe, expondo apenas o que é necessário para uso da classe
- Facilidade de manutenção: permite modificar a implementação interna sem afetar o codigo externo que usa a classe, tornando a manutenção mais fácil.
- Modularidade: Ajuda a dividir o programa em partes menores e mais gerenciáveis.
*/
