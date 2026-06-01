import java.util.Scanner;

public class Exercício04 {

    public static char verificarNumero(int valor) {
        if (valor > 0) {
            return 'P';
        } else {
            return 'N';
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        char resultado = verificarNumero(numero);

        System.out.println("Resultado: " + resultado);

        scanner.close();
    }
}