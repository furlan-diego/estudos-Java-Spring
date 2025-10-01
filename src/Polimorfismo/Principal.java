package Polimorfismo;

public class Principal {
    public static void main(String[] args) {

        int sabaoEmPo = 1;
        int mamao = 2;
        double sabonete = 2.50;
        double arroz = 5.90;
        Integer batata = 6;
        Integer cenoura = 7;
        Integer melancia = 5;

        int total = Calculadora.somar(sabaoEmPo, mamao);
        double totalDouble = Calculadora.somar(sabonete,arroz);
        Integer totalInteger = Calculadora.somar(batata,cenoura,melancia);

        Carro fusca = new Carro();
        fusca.mover();
        /*A saida será O carro está se movendo, isso porque o compilador vai executar em tempo de execução, isso porque
         na classe filha Carro extendemos da classe pai Transporte.
         Quando usamos a annotation @Override a nossa JVM(compilador) usa o metodo mover do Carro e não do Transporte.*/


    }
}
// Temos o exemplo de Polimorfismo de compilação(sobrecarga de metodos),
// onde podemos dar o mesmo nome para o metodo(somar) e podemos escolher qua será executado em tempo de execução.