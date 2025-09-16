import java.util.Scanner;

public class RankingNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] alunos = new String[5];
        double[][] notas = new double[5][2];
        double[] medias = new double[5];

        System.out.println("Digite o nome dos 5 alunos e suas duas notas:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Nome do aluno " + (i + 1) + ": ");
            alunos[i] = scanner.next();

            System.out.print("Nota 1 para " + alunos[i] + ": ");
            notas[i][0] = scanner.nextDouble();

            System.out.print("Nota 2 para " + alunos[i] + ": ");
            notas[i][1] = scanner.nextDouble();

            medias[i] = (notas[i][0] + notas[i][1]) / 2;
        }

        System.out.println("\nRanking de Notas:");
        for (int i = 0; i < 5; i++) {
            System.out.printf("Aluno: %s, Média: %.2f\n", alunos[i], medias[i]);
        }

        scanner.close();
    }
}

