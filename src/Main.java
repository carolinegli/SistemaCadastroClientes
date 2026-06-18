import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Buscar cliente");
            System.out.println("4 - Remover cliente");
            System.out.println("5 - Editar cliente");
            System.out.println("6 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    Cliente cliente = new Cliente(nome, cpf, email);
                    clientes.add(cliente);

                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:
                    if (clientes.isEmpty()) {
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {
                        for (Cliente c : clientes) {
                            System.out.println("------------------");
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o CPF para buscar: ");
                    String cpfBusca = scanner.nextLine();

                    boolean encontrado = false;

                    for (Cliente c : clientes) {
                        if (c.getCpf().equals(cpfBusca)) {
                            System.out.println("Cliente encontrado:");
                            System.out.println(c);
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Cliente não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o CPF para remover: ");
                    String cpfRemover = scanner.nextLine();

                    boolean removido = false;

                    for (int i = 0; i < clientes.size(); i++) {
                        if (clientes.get(i).getCpf().equals(cpfRemover)) {
                            clientes.remove(i);
                            System.out.println("Cliente removido com sucesso!");
                            removido = true;
                            break;
                        }
                    }

                    if (!removido) {
                        System.out.println("Cliente não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Digite o CPF do cliente que deseja editar: ");
                    String cpfEditar = scanner.nextLine();

                    boolean editado = false;

                    for (Cliente c : clientes) {
                        if (c.getCpf().equals(cpfEditar)) {

                            System.out.println("Digite o novo nome:");
                            String novoNome = scanner.nextLine();

                            System.out.println("Digite o novo email:");
                            String novoEmail = scanner.nextLine();

                            c.setNome(novoNome);
                            c.setEmail(novoEmail);

                            System.out.println("Cliente atualizado com sucesso!");
                            editado = true;
                            break;
                        }
                    }

                    if (!editado) {
                        System.out.println("Cliente não encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 6);

        scanner.close();
    }
}