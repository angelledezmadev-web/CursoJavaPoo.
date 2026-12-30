import java.util.Scanner;

public class AppSaludFitness {
    public static void main(String[] args) {
        System.out.println("***Aplicacion De Salud Fitness***");

        final var META_PASOS_DIARIOS = 1000;
        final var CALORIAS_POR_PASO = 0.04;
        var consola = new Scanner(System.in);

        System.out.println("Proporciona tu nombre");
        var nombre = consola.nextLine();

        System.out.println("Cuantos pasos diste hoy");
        var pasoUsuario = Integer.parseInt(consola.nextLine());

        var calorias_quemadas = pasoUsuario * CALORIAS_POR_PASO;

        if(pasoUsuario >= META_PASOS_DIARIOS){
            System.out.printf("""
                    Felicidades %s llegaste a la meta
                    Tus pasos fueron de: %d
                    Tus Calorias quemadas son de: %.2f
                    """,nombre,pasoUsuario,calorias_quemadas);
        }else{
            System.out.printf("""
                    Lo siento %s no llegaste a la meta
                    Tus pasos fueron de: %d
                    Tus calorias quemadas fueron de: %.2f 
                    """,nombre,pasoUsuario,calorias_quemadas);
        }
        //COM OPERADOR TERNARIO
        var meta_alcanzada = (pasoUsuario >= META_PASOS_DIARIOS) ? "Si llego :)": "No llego :(";
        System.out.println("meta_alcanzada con operador ternario = " + meta_alcanzada);
    }

}
