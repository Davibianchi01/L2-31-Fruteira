import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Kg de morangos: ");
        double kgMorango = sc.nextDouble();

        System.out.print("Kg de maçãs: ");
        double kgMaca = sc.nextDouble();

        double precoMorango = (kgMorango <= 5) ? 2.50 : 2.20;
        double precoMaca = (kgMaca <= 5) ? 1.80 : 1.50;

        double totalKg = kgMorango + kgMaca;
        double total = (kgMorango * precoMorango) + (kgMaca * precoMaca);

        if (totalKg > 8 || total > 25.0) {
            total *= 0.90;
        }

        System.out.printf("Valor a pagar: R$ %.2f%n", total);
    }
}
