import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Funcionario> lista = new ArrayList<>();

        System.out.print("Quantos funcionarios deseja cadastrar? ");
        int qtd = sc.nextInt();

        for (int i = 0; i < qtd; i++) {
            System.out.println("\nFuncionario " + (i + 1) + ":");
            System.out.print("Matricula: ");
            int mat = sc.nextInt();
            sc.nextLine(); // limpar o buffer depois de ler numero
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Salario: ");
            double sal = sc.nextDouble();

            lista.add(new Funcionario(mat, nome, sal));
        }

        // Exibir todos
        System.out.println("\n--- Lista de Funcionarios ---");
        for (Funcionario f : lista) {
            System.out.println(f);
        }

        // Buscar matricula
        System.out.print("\nDigite a matricula para buscar: ");
        int busca = sc.nextInt();
        boolean achou = false;
        
        for (Funcionario f : lista) {
            if (f.getMatricula() == busca) {
                System.out.println("Encontrado: " + f);
                achou = true;
                break;
            }
        }
        if (!achou) {
            System.out.println("Funcionario nao encontrado.");
        }

        // Media salarial
        double soma = 0;
        for (Funcionario f : lista) {
            soma += f.getSalario();
        }
        double media = soma / lista.size();
        System.out.println("\nMedia salarial: " + media);

        // Maior salario
        Funcionario maior = lista.get(0); // pega o primeiro pra comparar
        for (Funcionario f : lista) {
            if (f.getSalario() > maior.getSalario()) {
                maior = f;
            }
        }
        System.out.println("Funcionario com maior salario: " + maior);

        sc.close();
    }
}