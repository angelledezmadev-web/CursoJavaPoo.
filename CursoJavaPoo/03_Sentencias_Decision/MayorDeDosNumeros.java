import java.util.Scanner;

public class MayorDeDosNumeros {
    public static void main(String[] args) {

        var consola = new Scanner(System.in);

        System.out.println("***Sistema Mayor de 2 Numeros***");

        System.out.println("Proporciona un primer numero");
        var numeroPrimero = Integer.parseInt(consola.nextLine());
        System.out.println("Proporciona un segundo numero");
        var numeroSegundo = Integer.parseInt(consola.nextLine());

        var numeroMayor = numeroPrimero > numeroSegundo ? numeroPrimero : numeroSegundo;
        System.out.println("el numero Mayor es= " + numeroMayor);



    }
}
