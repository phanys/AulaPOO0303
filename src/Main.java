import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner reader = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        int valor = reader.nextInt();

        System.out.print("Digite o segundo valor: ");
        int valor2 = reader.nextInt();

        int conta = valor*valor2;

        System.out.printf("O resultado é: %d", conta);
    }
}
