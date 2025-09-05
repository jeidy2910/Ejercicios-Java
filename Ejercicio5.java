import java.util.Scanner;

public class Ejercicio5 {
    
    public static void main(String[] args) {
         Scanner scanner = new Scanner (System.in);

        int numero;
        int mayor;
        int menor;
        System.out.println("Ingrese el numero 1: ");
        numero = scanner.nextInt();
        mayor = numero;
        menor = numero;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Ingrese el numero " + i + ": ");
            numero = scanner.nextInt();

            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);

        scanner.close();
    }
}
