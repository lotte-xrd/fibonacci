import java.math.BigInteger;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o limite máximo da sequência: ");
        if (!scanner.hasNextBigInteger()) {
            System.out.println("Digite um número inteiro válido.");
            return;
        }
        BigInteger limite = scanner.nextBigInteger();

        BigInteger anterior = BigInteger.ZERO;
        BigInteger atual = BigInteger.ONE;
        boolean primeiro = true;

        while (anterior.compareTo(limite) <= 0) {
            if (!primeiro) {
                System.out.print(" ");
            }
            System.out.print(anterior);
            primeiro = false;

            BigInteger proximo = anterior.add(atual);
            anterior = atual;
            atual = proximo;
        }

        System.out.println();
        scanner.close();
    }
}