import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce las horas trabajadas: ");
        double horas = sc.nextDouble();

        double salario = horas * 12;
        System.out.printf("El salario semanal es: %.2f euros.%n", salario);

        sc.close();
    }
}
