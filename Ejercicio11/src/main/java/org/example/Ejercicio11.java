import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la cantidad en Kb: ");
        double kb = sc.nextDouble();

        double mb = kb / 1024;
        System.out.printf("%.2f Kb son %.2f Mb.%n", kb, mb);

        sc.close();
    }
}
