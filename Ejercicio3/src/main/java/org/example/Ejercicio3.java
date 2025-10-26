import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la cantidad en pesetas: ");
        double pesetas = sc.nextDouble();

        double euros = pesetas / 166.386;
        System.out.printf("%.2f pesetas son %.2f euros.%n", pesetas, euros);

        sc.close();
    }
}
