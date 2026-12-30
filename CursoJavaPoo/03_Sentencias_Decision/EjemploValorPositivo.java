import java.util.Scanner;

public class EjemploValorPositivo {
    public static void main(String[] args) {

        var consola = new Scanner(System.in);

        System.out.println("Revisar si un numero es positivo");

        System.out.println("Ingresa un numero: ");
        var numero = Integer.parseInt(consola.nextLine());

        if (numero >0){
            System.out.println("El numero es positivo");
        } else if (numero <0) {
            System.out.println("El numero es negativo");
        }else{
            System.out.println("El numero es cero");
        }


    }
}
