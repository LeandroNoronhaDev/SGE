import java.util.Scanner;

class Aluno {
    int matricula;
    String nome;
    int idade;
    float nota1;
    float nota2;
    float media;
    boolean aprovado;
}

public class SGE {

    static final int MAX = 100;
    static Aluno[] alunos = new Aluno[MAX];
    static int qtd = 0;
    static Scanner scanner = new Scanner(System.in);

    static float calcularMedia(float nota1, float nota2) {
        return (nota1 + nota2) / 2.0f;
    }

    static void salvarArquivo() {
    }

    static void carregarArquivo() {
    }

    static void cadastrarAluno() {
        if (qtd >= MAX) {
            System.out.println("\nLimite maximo atingido.");
            return;
        }

        System.out.println("\n========== CADASTRO DE ALUNO ==========");

        alunos[qtd] = new Aluno();
        alunos[qtd].matricula = qtd + 1;

        System.out.print("Nome: ");
        alunos[qtd].nome = scanner.nextLine();

        System.out.print("Idade: ");
        alunos[qtd].idade = scanner.nextInt();

        System.out.print("Nota 1: ");
        alunos[qtd].nota1 = scanner.nextFloat();

        System.out.print("Nota 2: ");
        alunos[qtd].nota2 = scanner.nextFloat();

        scanner.nextLine(); 

        alunos[qtd].media = calcularMedia(alunos[qtd].nota1, alunos[qtd].nota2);
        alunos[qtd].aprovado = alunos[qtd].media >= 7;

        qtd++;
        salvarArquivo();
        System.out.println("\nAluno cadastrado com sucesso!");
    }

    static void listarAlunos() {
        System.out.println("\n========== LISTA DE ALUNOS ==========");
        if (qtd == 0) {
            System.out.println("\nNenhum aluno cadastrado.");
            return;
        }

        for (int i = 0; i < qtd; i++) {
            System.out.println("\nMatricula: " + alunos[i].matricula);
            System.out.println("Nome: " + alunos[i].nome);
            System.out.println("Idade: " + alunos[i].idade);
            System.out.printf("Nota 1: %.2f\n", alunos[i].nota1);
            System.out.printf("Nota 2: %.2f\n", alunos[i].nota2);
            System.out.printf("Media: %.2f\n", alunos[i].media);
            
            if (alunos[i].aprovado) {
                System.out.println("Status: APROVADO");
            } else {
                System.out.println("Status: REPROVADO");
            }
        }
    }

    static void buscarAluno() {
        boolean encontrado = false;
        System.out.print("\nDigite o nome do aluno: ");
        String busca = scanner.nextLine();

        for (int i = 0; i < qtd; i++) {
            if (alunos[i].nome.toLowerCase().contains(busca.toLowerCase())) {
                System.out.println("\nAluno encontrado!");
                System.out.println("Matricula: " + alunos[i].matricula);
                System.out.println("Nome: " + alunos[i].nome);
                System.out.println("Idade: " + alunos[i].idade);
                System.out.printf("Media: %.2f\n", alunos[i].media);
                
                if (alunos[i].aprovado) {
                    System.out.println("Status: APROVADO");
                } else {
                    System.out.println("Status: REPROVADO");
                }
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("\nAluno nao encontrado.");
        }
    }

    static void atualizarNotas() {
        System.out.print("\nDigite a matricula do aluno: ");
        int matricula = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < qtd; i++) {
            if (alunos[i].matricula == matricula) {
                System.out.print("Nova Nota 1: ");
                alunos[i].nota1 = scanner.nextFloat();

                System.out.print("Nova Nota 2: ");
                alunos[i].nota2 = scanner.nextFloat();

                scanner.nextLine();

                alunos[i].media = calcularMedia(alunos[i].nota1, alunos[i].nota2);
                alunos[i].aprovado = alunos[i].media >= 7;

                salvarArquivo();
                System.out.println("\nNotas atualizadas com sucesso!");
                return;
            }
        }
        System.out.println("\nAluno nao encontrado.");
    }

    static void removerAluno() {
        System.out.print("\nDigite a matricula do aluno: ");
        int matricula = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < qtd; i++) {
            if (alunos[i].matricula == matricula) {
                for (int j = i; j < qtd - 1; j++) {
                    alunos[j] = alunos[j + 1];
                }
                alunos[qtd - 1] = null;
                qtd--;
                salvarArquivo();
                System.out.println("\nAluno removido com sucesso!");
                return;
            }
        }
        System.out.println("\nAluno nao encontrado.");
    }

    static void exibirAprovados() {
        System.out.println("\n========== ALUNOS APROVADOS ==========");
        for (int i = 0; i < qtd; i++) {
            if (alunos[i].aprovado) {
                System.out.printf("\n%s - Media: %.2f\n", alunos[i].nome, alunos[i].media);
            }
        }
    }

    static void exibirReprovados() {
        System.out.println("\n========== ALUNOS REPROVADOS ==========");
        for (int i = 0; i < qtd; i++) {
            if (!alunos[i].aprovado) {
                System.out.printf("\n%s - Media: %.2f\n", alunos[i].nome, alunos[i].media);
            }
        }
    }

    static void menu() {
        System.out.println("\n========== SISTEMA ESCOLAR ==========");
        System.out.println("1 - Cadastrar Aluno");
        System.out.println("2 - Listar Alunos");
        System.out.println("3 - Buscar Aluno");
        System.out.println("4 - Atualizar Notas");
        System.out.println("5 - Remover Aluno");
        System.out.println("6 - Exibir Aprovados");
        System.out.println("7 - Exibir Reprovados");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    public static void main(String[] args) {
        int opcao;
        carregarArquivo();

        do {
            menu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    listarAlunos();
                    break;
                case 3:
                    buscarAluno();
                    break;
                case 4:
                    atualizarNotas();
                    break;
                case 5:
                    removerAluno();
                    break;
                case 6:
                    exibirAprovados();
                    break;
                case 7:
                    exibirReprovados();
                    break;
                case 0:
                    System.out.println("\nEncerrando sistema...");
                    break;
                default:
                    System.out.println("\nOpcao invalida.");
            }
        } while (opcao != 0);
    }
}