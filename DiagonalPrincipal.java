import java.util.Random;

public class DiagonalPrincipal {
    public static void main(String[] args) {
        int[][] matriz = new int[4][4];
        Random random = new Random();

        System.out.println("Matriz 4x4 preenchida aleatoriamente:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matriz[i][j] = random.nextInt(100); // Números aleatórios entre 0 e 99
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nElementos da Diagonal Principal:");
        for (int i = 0; i < 4; i++) {
            System.out.print(matriz[i][i] + " ");
        }
        System.out.println();
    }
}

