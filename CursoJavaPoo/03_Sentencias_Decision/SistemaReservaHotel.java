import java.util.Scanner;

public class SistemaReservaHotel {
    public static void main(String[] args) {

        var consola = new Scanner(System.in);
        final var CUARTO_CON_VISTA = 190.5;
        final var CUARTO_SIN_VISTA = 150.5;

        System.out.println("***Sistema de Reserva de Hotel***");

        System.out.println("Proporcione su nombre");
        var nombreCliente = consola.nextLine();

        System.out.println("Proporciones dias de estancia");
        var diasEstancia = Integer.parseInt(consola.nextLine());

        System.out.println("Desea su cuarto con vista al mar?");
        var cuartoVista = Boolean.parseBoolean(consola.nextLine());

        var costoTotal = 0.0; //tambien se puede dejar vacia

        if (cuartoVista) {
            costoTotal= diasEstancia * CUARTO_CON_VISTA;
        }else{
            costoTotal= diasEstancia * CUARTO_SIN_VISTA;

        }

        System.out.println("-------DETALLES RESERVACION-------");
        System.out.printf("""
                Cliente: %s 
                Dias de estadia %d
                Costo Total: $%.2f
                Habitacion con vista al mar: %s
                """,nombreCliente,diasEstancia,costoTotal,
                cuartoVista ? "Si" : "No :(");
    }
}
