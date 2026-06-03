import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        final double SALARIO_BASE = 2000.00;
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE FOLHA DE PAGAMENTO ===");
            System.out.println("1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionário Comissionado");
            System.out.println("3 - Cadastrar Funcionário de Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // consumir newline

            switch (opcao) {
                case 1:
                    cadastrarPadrao(scanner, funcionarios, SALARIO_BASE);
                    break;
                case 2:
                    cadastrarComissionado(scanner, funcionarios, SALARIO_BASE);
                    break;
                case 3:
                    cadastrarProducao(scanner, funcionarios, SALARIO_BASE);
                    break;
                case 4:
                    gerarFolha(funcionarios);
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrarPadrao(Scanner sc, ArrayList<Funcionario> lista, double salarioBase) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Matrícula: ");
        int matricula = sc.nextInt();
        sc.nextLine();

        lista.add(new FuncionarioPadrao(nome, matricula, salarioBase));
        System.out.println("Funcionário Padrão cadastrado com sucesso!\n");
    }

    private static void cadastrarComissionado(Scanner sc, ArrayList<Funcionario> lista, double salarioBase) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Matrícula: ");
        int matricula = sc.nextInt();
        System.out.print("Valor total de vendas: R$ ");
        double vendas = sc.nextDouble();
        System.out.print("Percentual de comissão (%): ");
        double percentual = sc.nextDouble();
        sc.nextLine();

        lista.add(new FuncionarioComissionado(nome, matricula, salarioBase, vendas, percentual));
        System.out.println("Funcionário Comissionado cadastrado com sucesso!\n");
    }

    private static void cadastrarProducao(Scanner sc, ArrayList<Funcionario> lista, double salarioBase) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Matrícula: ");
        int matricula = sc.nextInt();
        System.out.print("Quantidade de peças: ");
        int qtdePecas = sc.nextInt();
        System.out.print("Valor por peça: R$ ");
        double valorPeca = sc.nextDouble();
        sc.nextLine();

        lista.add(new FuncionarioProducao(nome, matricula, salarioBase, qtdePecas, valorPeca));
        System.out.println("Funcionário de Produção cadastrado com sucesso!\n");
    }

    private static void gerarFolha(ArrayList<Funcionario> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado ainda.\n");
            return;
        }

        System.out.println("\n=== FOLHA DE PAGAMENTO ===");
        System.out.println("Total de colaboradores: " + lista.size() + "\n");

        for (Funcionario f : lista) {
            f.exibirDados();
            System.out.println("---------------------------");
        }
    }
}
