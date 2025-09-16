import java.util.Random;

public class NumerosParesImpares {
    public static void main(String[] args) {
        int[] numeros = new int[15];
        Random random = new Random();

        System.out.println("Números gerados:");
        for (int i = 0; i < 15; i++) {
            numeros[i] = random.nextInt(100) + 1; // Números entre 1 e 100
            System.out.print(numeros[i] + " ");
        }
        System.out.println("\n");

        System.out.println("Números Pares:");
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                System.out.print(numero + " ");
            }
        }
        System.out.println("\n");

        System.out.println("Números Ímpares:");
        for (int numero : numeros) {
            if (numero % 2 != 0) {
                System.out.print(numero + " ");
            }
        }
        System.out.println();
    }
}

