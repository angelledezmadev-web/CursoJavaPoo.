import java.util.Scanner;

public class SistemaAutenticacion {
    public static void main(String[] args) {

        final String usuario = "admin";
        final String contraseña = "123";

        System.out.println("***Sistema de Autenticacion***");

        var consola = new Scanner(System.in);


        System.out.println("Ingrese el nombre del empleado");
        var user = consola.nextLine();

        System.out.println("Ingrese el password del empleado");
        var password = consola.nextLine();

        var authentication = usuario.equals(user) && contraseña.equals(password);
        System.out.println("authentication es  = " + authentication);

    }
}
