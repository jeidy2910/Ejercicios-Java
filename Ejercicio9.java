import java.util.Scanner;

public class Ejercicio9 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String ContraseñaCorrecta = "admin1234";
        String ContraseñaIngresada = "";
        System.out.println("Ingrese la contraseña: ");
        ContraseñaIngresada = scanner.nextLine();

        if (ContraseñaIngresada.equals(ContraseñaCorrecta)) {
            System.out.println("Contraseña correcta.");
        } else {
            System.out.println("Contraseña incorrecta.");
        }
     
        scanner.close();
    }
}
