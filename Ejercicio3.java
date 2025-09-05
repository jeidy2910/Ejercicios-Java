import java.util.Scanner;

public class Ejercicio3 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        int positivos = 0;
        int negativos = 0;
      for (int i = 1; i <= 10; i++) {
        System.out.println("Ingrese el numero " + i + " : ");
        int numero = scanner.nextInt();
        if (numero > 0) {
            positivos++;
        }else if (numero < 0) {
            negativos++;
        }
      }
        System.out.println("Cantidad de numeros positivos: " + positivos);
        System.out.println("Cantidad de numeros negativos: " + negativos);

        scanner.close();
    }

}
