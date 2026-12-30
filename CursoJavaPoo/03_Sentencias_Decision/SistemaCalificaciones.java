import java.util.Scanner;

public class SistemaCalificaciones {
    public static void main(String[] args) {

        var consola = new Scanner(System.in);

        System.out.println("Sistema Calificaciones");

        System.out.println("proporciona tu calificacion numerica");
        var calificacionNumerica = Double.parseDouble(consola.nextLine());

        String calificacionLetra= "";

       if (calificacionNumerica >= 9 && calificacionNumerica <= 10)
           calificacionLetra = "A";
       else if (calificacionNumerica >= 8 && calificacionNumerica < 9)
           calificacionLetra = "B";
       else if (calificacionNumerica >= 7 && calificacionNumerica < 8)
           calificacionLetra = "C";
       else if (calificacionNumerica >= 6 && calificacionNumerica < 7)
           calificacionLetra = "D";
       else if (calificacionNumerica >= 0 && calificacionNumerica < 6)
           calificacionLetra = "F";
       else
           calificacionLetra = "Calificacion no valida";
        System.out.printf("La calificacion %.1f es equivalente a %s",calificacionNumerica,calificacionLetra);

    }
}
