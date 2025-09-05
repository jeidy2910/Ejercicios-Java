import java.util.Scanner;

public class Ejercicio10 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double saldo = 1000000;
        int opcion;

        do {
            System.out.println("Seleccione una opción:");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Su saldo es: " + saldo);
                    break;
                case 2:
                    System.out.println("Ingrese la cantidad que quiere retirar:");
                    double retiro = scanner.nextDouble();
                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso. Su saldo es: " + saldo);
                    } else {
                        System.out.println("Fondos insuficientes.");
                    }
                    break;
                case 3:
                    System.out.println("Ingrese la cantidad que quiere depositar:");
                    double deposito = scanner.nextDouble();
                    saldo += deposito;
                    System.out.println("Depósito exitoso. Su saldo es: " + saldo);
                    break;
                case 4:
                    System.out.println("Gracias por usar el cajero ");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);

        scanner.close();
    }
}

