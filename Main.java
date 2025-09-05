import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

       System.out.println("Ingrese su edad: ");
       Integer edad = scanner.nextInt();

       if (edad >= 1 && edad <= 12) {
           System.out.println("Eres un niño.");
       } else if (edad >= 13 && edad <= 17) {
           System.out.println("Eres un adolescente.");
       } else if (edad >= 18 && edad <= 59) {
           System.out.println("Eres un adulto.");
       } else if (edad >= 60 && edad <= 120) {
           System.out.println("Eres un anciano.");
      }
      scanner.close();
    }
}