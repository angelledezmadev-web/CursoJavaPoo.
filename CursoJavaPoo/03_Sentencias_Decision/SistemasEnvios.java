import java.io.Console;
import java.util.Scanner;

public class SistemasEnvios {
    public static void main(String[] args) {

        final var PRECIO_NACIONAL = 10.0;
        final var PRECIO_INTERNACIONAL = 20.0;
        var consola = new Scanner(System.in);

        System.out.println("***Sistemas Envios ***");
        System.out.println("Ingrese el destino de su paquete (nacional/Internacional):");
        var destinoPaquete = consola.nextLine();

        System.out.println("Ingresa el peso de tu paquete ( en kg)");
        var pesoPaquete = Double.parseDouble(consola.nextLine());

        if(destinoPaquete.equalsIgnoreCase("nacional")){
            System.out.println("el precio es " + PRECIO_NACIONAL * pesoPaquete);
        }else if(destinoPaquete.equalsIgnoreCase("internacional")){
            System.out.println("el precio es " + PRECIO_INTERNACIONAL * pesoPaquete);
        }else{
            System.out.println("el destino es invalido");
        }
    }
}
