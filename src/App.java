import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero = -1;
        int soma = 0;

        while (numero != 0) {
            System.out.print("Digite um número (0 para encerrar): ");
            numero = sc.nextInt();

            if (numero != 0) {
                soma += numero;
            }
        }

        System.out.println("Soma total: " + soma);

        sc.close();
    }
}
