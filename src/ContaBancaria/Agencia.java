package ContaBancaria;

public class Agencia {
    public static void main(String[] args) {

        ContaBancaria minhaConta = new ContaBancaria("Diego", 500);

        minhaConta.setTitular(" Diego Furlan"); //Modifiquei o titular, antes Diego agora Diego Furlan
        minhaConta.setSaldo(minhaConta.getSaldo() + 500); //peguei o saldo que já existia e somei o novo saldo

        //Podemos usar os metodos gette e setter para acessar e modificar os meus atributos.
        String titularDaConta = minhaConta.getTitular();
        double saldoFinal = minhaConta.getSaldo();

        System.out.println("O titular da conta é :" + titularDaConta + " e o saldo final é :" + saldoFinal);

        ContaBancaria contaMinhaMae = new ContaBancaria("Maria");//Neste exemplo, passamos somente um dos atributos, portanto o saldo inicia em 0.

        System.out.println("O titular da conta é: " + contaMinhaMae.getTitular() + " e o saldo final é: " + contaMinhaMae.getSaldo());
    }
}
