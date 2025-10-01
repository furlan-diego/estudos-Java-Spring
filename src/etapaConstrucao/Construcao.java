package etapaConstrucao;

public interface Construcao {

    void construir();
    void pintar(String cor);
    int calcularCustoConstrucao( int custoPorMetro);
}

//Na Interface, não temos os modificadores de acesso.
//Elas podem ter metodos sem retorno(void) e metodos com retorno( int, String, double)

/*Todas as classes que implementarem essa interface Construcao precisam obrigatoriamente implementar os metodos desta interface.
Estou implementando na classe PlantaCasa, portanto devo implementar os metodos lá obrigatoriamente.
 */

