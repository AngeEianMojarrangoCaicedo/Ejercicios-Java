import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la nota del primer examen: ");
        double nota1 = sc.nextDouble();

        System.out.print("¿Qué nota quieres sacar en el trimestre?: ");
        double notaFinal = sc.nextDouble();

        double nota2 = (notaFinal - nota1 * 0.4) / 0.6;
        System.out.printf("Para tener un %.2f en el trimestre necesitas sacar un %.2f en el segundo examen.%n",
                notaFinal, nota2);

        sc.close();
    }
}
