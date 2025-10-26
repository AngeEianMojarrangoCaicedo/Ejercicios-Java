import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la cantidad en Mb: ");
        double mb = sc.nextDouble();

        double kb = mb * 1024;
        System.out.printf("%.2f Mb son %.2f Kb.%n", mb, kb);

        sc.close();
    }
}
