package estruturaRepeticao;

import java.util.HashMap;
import java.util.Map;

public class EstudoHashMap {
    public static void main(String[] args) {

        HashMap<String, Double> notasAlunos = new HashMap<>();
        notasAlunos.put("Alice", 9.5);
        notasAlunos.put("Matheus", 8.0);
        notasAlunos.put("Bob", 7.5);
        notasAlunos.put("Carol", 10.0);

        //Forma de iterar sobre um HashMap, utilizamos o keySet.
        for (String nome : notasAlunos.keySet()) {
            double nota = notasAlunos.get(nome);
            System.out.println("Aluno: " + nome + ", Nota: " + nota);
        }

//      //Podemos filtrar pegando apenas um dos elementos do HashMap.
        System.out.println("A nota da Alice é: " + notasAlunos.get("Alice"));


        //Podemos usar outra forma de iterar sobre um HashMap, usando o entry
        //A diferença é que nesse exemplo estamos iterando pegando a chave e o valor.
        for (Map.Entry<String, Double> nota : notasAlunos.entrySet()) {
            String nome = nota.getKey();
            Double valor = nota.getValue();
            System.out.println("Aluno: " + nome + ", Nota: " + valor);
        }

        //Podemos pegar o tamanho do HasmMap.
        int tamanho = notasAlunos.size();
        System.out.println(tamanho);

        //Podemos remover os elementos, conforme exemplo.
        notasAlunos.remove("Carol");
        System.out.println(notasAlunos);
    }

}

//É utilizado para armazenar pares de chave-valor.
//Faz parte do pacote java.util
//Chave-Valor: Um HashMap armazena dados em pares de chave-valor
//Cada chave é única e está associada a um valor.