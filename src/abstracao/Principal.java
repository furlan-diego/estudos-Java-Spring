package abstracao;

public class Principal {

    public static void main(String[] args) {
    Funcionario joao = new Funcionario(" Rua das Floes", " São Paulo", " 1542", "Sp",
            "03977-670", "Paulo da Silva", " 321.236.098-46", "vendedor");

    Cliente joana = new Cliente("Rua das Rosas", "Rio de Janeiro", "RJ",
            "03876-980", "Joana Almeida","321.235.043-48");

        System.out.println(joana);
        joao.mostrarEndereco();
        System.out.println(joao);
        joana.mostrarEndereco();
    }
}
