import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {
        char[][] tabuleiro = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
        Scanner scanner = new Scanner(System.in);
        char jogadorAtual = 'X';
        int jogadas = 0;

        System.out.println("Bem-vindo ao Jogo da Velha simplificado!");

        while (true) {
            exibirTabuleiro(tabuleiro);
            System.out.println("Jogador " + jogadorAtual + ", digite sua jogada (linha e coluna de 0 a 2):");
            System.out.print("Linha: ");
            int linha = scanner.nextInt();
            System.out.print("Coluna: ");
            int coluna = scanner.nextInt();

            if (linha >= 0 && linha < 3 && coluna >= 0 && coluna < 3 && tabuleiro[linha][coluna] == ' ') {
                tabuleiro[linha][coluna] = jogadorAtual;
                jogadas++;

                // Lógica de vitória e empate não implementada para simplificação
                // Apenas alterna o jogador e continua

                if (jogadorAtual == 'X') {
                    jogadorAtual = 'O';
                } else {
                    jogadorAtual = 'X';
                }
            } else {
                System.out.println("Posição inválida ou já ocupada. Tente novamente.");
            }

            if (jogadas == 9) {
                exibirTabuleiro(tabuleiro);
                System.out.println("Fim do jogo! (Empate ou todas as casas preenchidas)");
                break;
            }
        }
        scanner.close();
    }

    public static void exibirTabuleiro(char[][] tabuleiro) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tabuleiro[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
}

