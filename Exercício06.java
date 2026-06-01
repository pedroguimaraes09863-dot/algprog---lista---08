import java.util.Scanner;

public class Exercício06 {

    // Função que faz a conversão
    public static void converterHorario(int hora24, int minuto) {
        int hora12;
        char periodo;

        if (hora24 == 0) {
            hora12 = 12;
            periodo = 'A';
        } 
        else if (hora24 < 12) {
            hora12 = hora24;
            periodo = 'A';
        } 
        else if (hora24 == 12) {
            hora12 = 12;
            periodo = 'P';
        } 
        else {
            hora12 = hora24 - 12;
            periodo = 'P';
        }

        imprimirHorario(hora12, minuto, periodo);
    }

    // Função responsável pela saída
    public static void imprimirHorario(int hora, int minuto, char periodo) {
        String ampm = (periodo == 'A') ? "A.M." : "P.M.";

        System.out.printf("Horário convertido: %d:%02d %s%n", hora, minuto, ampm);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            System.out.print("Digite a hora (0-23): ");
            int hora = scanner.nextInt();

            System.out.print("Digite os minutos: ");
            int minuto = scanner.nextInt();

            converterHorario(hora, minuto);

            System.out.print("Deseja converter outro horário? (s/n): ");
            continuar = scanner.next();

        } while (continuar.equalsIgnoreCase("s"));

        scanner.close();
    }
}