import java.util.Scanner;

public class Comparacion_De_Cadenas {

    public static void main(String[] args) {
        final String PALABRA_SECRETA = "java";

        Scanner scanner = new Scanner(System.in);
        System.out.print("Escribe una palabra: ");
        String entrada = scanner.next(); // Lee una sola palabra (sin espacios)

        if (PALABRA_SECRETA.equals(entrada)) {
            System.out.println("¡Coincide exactamente!");
        } else if (PALABRA_SECRETA.equalsIgnoreCase(entrada)) {
            System.out.println("Coincide, pero revisa mayúsculas/minúsculas.");
        } else {
            System.out.println("No coincide.");
        }

        scanner.close();
        System.out.println("---------------------------");
        System.out.println("Con == : " + (entrada == PALABRA_SECRETA));
    }
}