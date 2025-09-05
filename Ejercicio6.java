import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
       Scanner scanner = new Scanner (System.in);

         System.out.println("Ingrese un numero entero: ");
         int numero = scanner.nextInt();

         int suma = 0;
            for (int i = 1; i <= numero; i++) {
                if (i % 2 == 0) {
                    suma += i;
                    }
            }
            System.out.println("La suma de los numeros pares desde 1 hasta " + numero + " es: " + suma);
       scanner.close();
    }
}
