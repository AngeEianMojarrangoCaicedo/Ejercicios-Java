import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la cantidad en euros: ");
        double euros = sc.nextDouble();

        double pesetas = euros * 166.386;
        System.out.printf("%.2f euros son %.2f pesetas.%n", euros, pesetas);

        sc.close();
    }
}
