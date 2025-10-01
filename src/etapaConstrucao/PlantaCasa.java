package etapaConstrucao;

public class PlantaCasa implements Construcao {
    //Atributos:
    int metragem;
    int numeroQuartos;
    int numeroBanheiros;
    String corDaCasa;
    String materialUtilizado;

    //Metodos: Podemos criar por exemplo o metodo construiur e o metodo pintar.
    @Override
    public void construir() {
        System.out.println("A casa foi construida, suas características são: ");
        System.out.println("Metragem: " + metragem);
        System.out.println("Numero de Quartos: " + numeroQuartos);
        System.out.println("Numero de Banheiros: " + numeroBanheiros);
        System.out.println("Material: " + materialUtilizado);
    }

    @Override
    public void pintar(String cor) {
        System.out.println("Pintando a casa com a cor: " + cor);
    }

    @Override
    public int calcularCustoConstrucao(int custoPorMetro) {
        return metragem + custoPorMetro;
    }

    public void mudarCorCasa(String branco) {
    }

    public int calcularMetragem() {
        return 0;
    }

    public void alterarCaracteristicas(int metragem, int numeroQuartos, int numeroBanheiros, String materialUtilizado) {
    }

    public void pintar() {
    }
}

/*Os metodos que possuem o @Override, são aqueles que foram implementados a partir da Interface. O @Override é uma annotation.*/
