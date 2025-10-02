package associacao;

import java.util.List;

public class Departamento {

    private String nome;
    private List<Funcionarios> listaDeFuncionarios;

    public Departamento(String nome, List<Funcionarios> listadeFuncionarios) {
        this.nome = nome;
        this.listaDeFuncionarios = listadeFuncionarios;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Funcionarios> getListadeFuncionarios() {
        return listaDeFuncionarios;
    }

    public void setListadeFuncionarios(List<Funcionarios> listadeFuncionarios) {
        this.listaDeFuncionarios = listadeFuncionarios;
    }

    public void mostrarFuncionarios(){
        System.out.println("Nome do departamento: " + nome);
        listaDeFuncionarios.forEach(funcionarios -> System.out.println(funcionarios.getNome()));
        //Estamos usando o forEach para iterar sobre o nosso Arraylist e fazer a impressão de cada um dos itens.

    }
}
