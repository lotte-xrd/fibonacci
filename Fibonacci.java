import java.math.BigInteger;
import java.util.Scanner;

/*
 * Como executar:
 * 1. Salve este arquivo como Fibonacci.java.
 * 2. Compile com: javac Fibonacci.java
 * 3. Execute com: java Fibonacci
 * 4. Digite um limite inteiro; serão mostrados os termos que não o ultrapassam.
 */
public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o limite inteiro da sequência: ");
        if (!scanner.hasNextBigInteger()) {
            System.out.println("Digite um número inteiro válido.");
            return;
        }
        BigInteger limite = scanner.nextBigInteger();

        // Os dois valores guardam termos consecutivos da sequência.
        BigInteger anterior = BigInteger.ZERO;
        BigInteger atual = BigInteger.ONE;
        boolean primeiro = true;

        // Exibe os termos até o próximo ultrapassar o limite informado.
        while (anterior.compareTo(limite) <= 0) {
            if (!primeiro) {
                System.out.print(" ");
            }
            System.out.print(anterior);
            primeiro = false;

            // Soma os termos atuais para obter o próximo da sequência.
            BigInteger proximo = anterior.add(atual);
            anterior = atual;
            atual = proximo;
        }

        System.out.println();
        scanner.close();
    }
}