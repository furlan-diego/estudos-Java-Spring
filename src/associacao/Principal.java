package associacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        Carro fusca = new Carro(20);
        fusca.mostrarCilindradas();


        Funcionarios joao = new Funcionarios("Joao");
        Funcionarios joana = new Funcionarios("Joana");
        Funcionarios matheus = new Funcionarios("Matheus");
        //Aqui estamos criando um ArrayList de funcionarios para adicionar os funcionarios.
        List<Funcionarios> listaDeFuncionarios = new ArrayList<>();
        listaDeFuncionarios.add(joana);
        listaDeFuncionarios.add(joao);
        listaDeFuncionarios.add(matheus);

        Departamento ti = new Departamento("TI", listaDeFuncionarios);
        ti.mostrarFuncionarios();

        //neste exemplo estamos usando uma lista vazia, para isso usamos a classe do Java: Collection.emptyList
        Departamento marketing = new Departamento("Marketing", Collections.emptyList());
        marketing.mostrarFuncionarios();

    }
}

