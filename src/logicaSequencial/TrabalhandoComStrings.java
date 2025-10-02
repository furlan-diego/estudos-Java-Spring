package logicaSequencial;

public class TrabalhandoComStrings {

    public static void main(String[] args) {

        String nome = "Joana";
        String sobrenome = "da Silva ";

        int tamanhoDaString = nome.length();
        boolean saoIguais = nome.equals(sobrenome);
        String nomeCompleto = nome.concat(sobrenome);


        System.out.println("Olá " + nome.toUpperCase() + " seu nome tem " + tamanhoDaString + " caracteres");
        System.out.println("Os nomes são iguais: " + saoIguais);
        System.out.println("Nome completo: " + nomeCompleto);
    }
}
