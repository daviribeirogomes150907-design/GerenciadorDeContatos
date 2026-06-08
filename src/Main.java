import java.util.ArrayList;
import java.util.Scanner;

public class Main  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> historico = new ArrayList<>();

        System.out.println("Bem vindo ao gerenciador de contatos!");
        while (true) {
            System.out.println("O que você deseja acessar?");
            System.out.println("1- Novo Contato");
            System.out.println("2- Editar Contato");
            System.out.println("3- Excluir Contato");
            System.out.println("4- Listar Contatos");
            System.out.println("5- Sair");

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome do contato: ");
                    String nome = sc.next();
                    System.out.println("Digite o telefone:");
                    String telefone = sc.next();
                    System.out.println("Digite o email:");
                    String email = sc.next();
                    historico.add(nome + " | " + telefone + " | " + email + " | " +
                            " ");
                    break;
                case 2:
                    System.out.println("Digite o índice do contato que deseja editar:");
                    for (int i = 0; i < historico.size(); i++) {
                        System.out.println(i + " - " + historico.get(i));
                    }
                    int indiceEditar = sc.nextInt();
                    if (indiceEditar >= 0 && indiceEditar < historico.size()) {
                        System.out.println("Digite o novo nome:");
                        String novoNome = sc.next();
                        System.out.println("Digite o novo telefone:");
                        String novoTelefone = sc.next();
                        System.out.println("Digite o novo email:");
                        String novoEmail = sc.next();
                        historico.set(indiceEditar, novoNome + " | " + novoTelefone + " | " + novoEmail);
                        System.out.println("Contato atualizado com sucesso!");
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;

                case 3:
                    System.out.println("Digite o índice do contato que deseja excluir:");
                    for (int i = 0; i < historico.size(); i++) {
                        System.out.println(i + " - " + historico.get(i));
                    }
                    int indiceExcluir = sc.nextInt();
                    if (indiceExcluir >= 0 && indiceExcluir < historico.size()) {
                        historico.remove(indiceExcluir);
                        System.out.println("Contato removido com sucesso!");
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;

                case 4:
                    System.out.println("Histórico de contatos:");
                    System.out.println(historico);
                    break;

                case 5:
                    System.out.println("Saindo...");
                    return;
            }

        }
    }
}