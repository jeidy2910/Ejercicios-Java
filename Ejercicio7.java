import java.util.Random;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        Random random = new Random();
        int secreto = random.nextInt( 50) + 1;
        int numero = 0;

        while (numero != secreto) {
            System.out.println("Adivina el numero entre 1 y 50: ");
            numero = scanner.nextInt();

            if (numero == secreto) {
                System.out.println("Felicidades! Adivinaste el numero.");
            } else if (numero > secreto) {
                System.out.println("El numero es menor");
            } else {
                System.out.println("El numero es mayor");
            }
            
        }
        

       scanner.close();
    }
}
