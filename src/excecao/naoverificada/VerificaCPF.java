package excecao.naoverificada;

import excecao.ConflictException;

import java.util.Scanner;

//Exemplo usando exception personalizada.

public class VerificaCPF {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu CPF: ");
        String verificaCPF = verificaCPF(scanner.nextLine());
        System.out.println(verificaCPF);
    }

    public static String verificaCPF(String cpf) {
        try {
            if (cpf.equals("0001234500045")) {
                throw new ConflictException("CPF já cadastrado" + cpf);
            } else {
                return "CPF válido. Usuário cadastrado.";
            }
        } catch (ConflictException e) {
            throw new ConflictException("CPF já cadastrado! " + cpf);
        }
    }
}


//Exemplo usando exception verificada.
//public class VerificaCPF {
//    public static void main(String[] args) {
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Digite seu CPF: ");
//        String verificaCPF = verificaCPF(scanner.nextLine());
//        System.out.println(verificaCPF);
//    }
//
//    public static String verificaCPF(String cpf) {
//        try {
//            if (cpf.equals("0001234500045")) {
//                throw new RuntimeException("CPF já cadastrado" + cpf);
//            } else {
//                return "CPF válido. Usuário cadastrado.";
//            }
//        } catch (RuntimeException e) {
//            throw new RuntimeException("CPF já cadastrado! " + cpf);
//        }
//    }
//}
