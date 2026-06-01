import java.util.Scanner;

public class Exercício05 {

    public static double somaImposto(double taxaImposto, double custo) {
        double valorFinal = custo + (custo * taxaImposto / 100);
        return valorFinal;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a taxa de imposto (%): ");
        double taxa = scanner.nextDouble();

        System.out.print("Digite o custo do item: ");
        double custo = scanner.nextDouble();

        double resultado = somaImposto(taxa, custo);

        System.out.println("Valor final com imposto: " + resultado);

        scanner.close();
    }
}