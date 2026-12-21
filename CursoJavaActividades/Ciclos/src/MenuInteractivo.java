import java.util.Scanner;
public class MenuInteractivo {
    public static void main(String[] args) {
        var consola = new Scanner(System.in);
        var salir = false;
        do {
            System.out.println("Menú:");
            System.out.println("1. Mostrar mensaje");
            System.out.println("2. Sumar dos números");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            var opcion = consola.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("¡Hola, bienvenido al menú interactivo!");
                    break;
                case 2:
                    System.out.print("Ingresa el primer número: ");
                    var num1 = consola.nextInt();
                    System.out.print("Ingresa el segundo número: ");
                    var num2 = consola.nextInt();
                    var suma = num1 + num2;
                    System.out.println("La suma es: " + suma);
                    break;
                case 3:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }
            System.out.println();
        } while (!salir);

    }
}