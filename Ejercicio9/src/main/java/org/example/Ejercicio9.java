import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el radio del cono: ");
        double r = sc.nextDouble();

        System.out.print("Introduce la altura del cono: ");
        double h = sc.nextDouble();

        double volumen = (Math.PI * Math.pow(r, 2) * h) / 3;
        System.out.printf("El volumen del cono es: %.2f%n", volumen);

        sc.close();
    }
}
