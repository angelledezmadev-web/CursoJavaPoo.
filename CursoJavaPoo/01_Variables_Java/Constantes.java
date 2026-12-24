public class Constantes {
    // Constante de clase (la forma más común en Java)
    public static final double PI = 3.141592653589793;
    public static final int MAX_INTENTOS = 3;
    public static final String MENSAJE_BIENVENIDA = "Bienvenido al sistema";

    public static void main(String[] args) {
        // Constante local (solo existe dentro de este método)
        final double IVA = 0.16;

        double subtotal = 1000.0;
        double total = subtotal + (subtotal * IVA);

        System.out.println(MENSAJE_BIENVENIDA);
        System.out.println("Máximo de intentos: " + MAX_INTENTOS);
        System.out.println("Valor de PI: " + PI);
        System.out.println("Total con IVA: " + total);

        // Si intentas reasignar una constante, el compilador marcará error:
        // IVA = 0.20; // Error: cannot assign a value to final variable IVA

        //ES UNA VARIABLE CUYO VALOR NO PUEDE MODIFICARSE PUES CAMBIARIA LA LOGICA DE TODO
        final int DIAS_SEMANA = 7;



    }

}
