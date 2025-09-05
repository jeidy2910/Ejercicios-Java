import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de numeros para el Fibonacci: ");
        int n = scanner.nextInt();
        int a = 0, b = 1;

        System.out.print("Serie Fibonacci: " + a + ", " + b);

        for (int i = 1; i < n; i++) {
            int c = a + b;
            System.out.print(", " + c);
            a = b;
            b = c;
        }

        System.out.println();
        scanner.close();
    }
}
