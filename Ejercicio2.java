import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Ingrese un numero del 1 al 10: ");
         Integer numero = scanner.nextInt();

         System.out.println("La tabla de multiplicar del numero " + numero + " es:");

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        scanner.close();
    }
}