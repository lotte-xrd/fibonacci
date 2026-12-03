import java.math.BigInteger;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos termos deseja mostrar? ");
        int quantidade = scanner.nextInt();

        if (quantidade < 0) {
            System.out.println("Digite um número igual ou maior que zero.");
            scanner.close();
            return;
        }

        BigInteger anterior = BigInteger.ZERO;
        BigInteger atual = BigInteger.ONE;

        for (int i = 0; i < quantidade; i++) {
            System.out.print(anterior);

            if (i < quantidade - 1) {
                System.out.print(" ");
            }

            BigInteger proximo = anterior.add(atual);
            anterior = atual;
            atual = proximo;
        }

        System.out.println();
        scanner.close();
    }
}