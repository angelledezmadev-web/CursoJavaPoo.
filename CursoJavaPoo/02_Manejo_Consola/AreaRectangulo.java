import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args) {


        var consola = new Scanner(System.in);

        System.out.println("Calcular el area y perimetro de un rectangulo");

        System.out.println("Ingresa la base");
        var base = Double.parseDouble(consola.nextLine());

        System.out.println("Ingresa la altura");
        var altura = Double.parseDouble(consola.nextLine());

        var perimetro = 2*(base + altura);
        var area = base*altura;

        System.out.printf("""
                \t Los resultados son:
                El area es: %.2f cm
                El perimetro es: %.2f cm
                """,area,perimetro);

    }
}
