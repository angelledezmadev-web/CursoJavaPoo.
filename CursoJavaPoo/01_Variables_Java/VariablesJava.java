import java.util.Scanner;

public class VariablesJava {
    public static void main(String[] args) {

        // Datos Primitivos

        int edad = 25;
        double precio = 99.9;
        boolean activo = true; // false;
        char letra = 'A';

        float decimal = 25.6f; //similar a double pero limitada a 32bits
        byte ochosbits = 5;
        short diescieisbits = 16;
        long sesentayCuatroBits = 64;


        // DATOS DE REFERENCIA QUE APUNTAN A OBJETOS EN MEMORIA
        //tambien funciones , cadenas , metodos arreglos , objetoss

        String nombre = "Ledezma";  //Para textos
        int[] numeros ={1,2,3};  //coleccion indexada de elementos del mismo tipo
        Scanner sc = new Scanner(System.in); //instancia creada a partir de una clase definida


        //TIPO DE DATO "VAR" PARA TODOS LOS TIPOS QUE INFIERE EL TIPO DE DATO

        var segNombre = "Pablo";

        //esta mal declararlo null porque da error y no sabe de tipo de dato inferir
        //var numero = null;

        //y se debe de declarar en su misma linea de trabajo
        /*var casa;
        casa = "FEa";*/






    }
}
