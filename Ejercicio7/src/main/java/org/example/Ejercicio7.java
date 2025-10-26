import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la base imponible: ");
        double base = sc.nextDouble();

        double total = base * 1.21; // IVA del 21%
        System.out.printf("El total de la factura con IVA es: %.2f%n", total);

        sc.close();
    }
}
