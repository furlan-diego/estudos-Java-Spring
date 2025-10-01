package heranca;

public class Principal {
    public static void main(String[] args) {

        Cachorro caramelo = new Cachorro();
        caramelo.latir();
        caramelo.comer("Raçao");
        caramelo.beberAgua();
        caramelo.dormir();

        Galinha gertrudes = new Galinha();
        gertrudes.ciscar();
        gertrudes.comer("Grão de Milho");
        gertrudes.beberAgua();
        gertrudes.dormir();
    }
}

/* Aqui na classe principal, estamos instanciando(criando os objetos: caramelo e gertrudes) e podemos chamar os metodos
herdados da classe pai Animal. */