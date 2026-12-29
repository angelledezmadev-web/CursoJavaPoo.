public class FormateoCadenas {

    public static void main(String[] args) {
        String nombre = "Ana";
        int edad = 25;
        double precio = 199.5;
        double descuento = 0.15;
        boolean activo = true;

        // ==========================================
        // 1. MARCADORES BÁSICOS (String.format)
        // ==========================================
        // String.format() [Estático]: crea un String nuevo reemplazando marcadores (%):
        // %s = texto (String)
        // %d = número entero (int, long)
        // %f = número decimal (float, double)
        // %b = booleano (true/false)
        // %n = salto de línea independiente del sistema operativo
        String basico = String.format(
                "Nombre: %s | Edad: %d | Precio: %f | Activo: %b%n",
                nombre, edad, precio, activo
        );
        System.out.print(basico);

        // ==========================================
        // 2. DECIMALES Y SEPARADOR DE MILES
        // ==========================================
        double total = 12345.6789;

        // %.2f -> redondea y muestra exactamente 2 decimales.
        System.out.println(String.format("2 decimales: $%.2f", total));
        // %,.2f -> agrega separador de miles y 2 decimales.
        System.out.println(String.format("Con miles: $%,.2f", total));
        // %% -> imprime el signo de porcentaje literal (%).
        System.out.println(String.format("Descuento: %.0f%%", descuento * 100));

        // ==========================================
        // 3. ANCHO, ALINEACIÓN Y RELLENO CON CEROS
        // ==========================================
        // %10s -> reserva 10 espacios, alineado a la derecha.
        // %-10s -> reserva 10 espacios, alineado a la izquierda.
        System.out.println(String.format("|%10s|%-10s|", "Derecha", "Izquierda"));

        // %05d -> rellena un entero con ceros a la izquierda hasta 5 dígitos.
        int folio = 42;
        System.out.println(String.format("Folio: %05d", folio));

        // Tabla simple bien alineada
        System.out.println(String.format("%-12s %10s", "Producto", "Precio"));
        System.out.println(String.format("%-12s $%9.2f", "Cuaderno", 45.5));
        System.out.println(String.format("%-12s $%9.2f", "Laptop", 15999.99));

        // ==========================================
        // 4. MÉTODO formatted() [Java 15+]
        // ==========================================
        // Hace lo mismo que String.format(), pero se llama directamente sobre la cadena.
        String plantilla = "Usuario: %s (%d años) - Saldo: $%.2f".formatted(nombre, edad, precio);
        System.out.println(plantilla);

        // ==========================================
        // 5. IMPRIMIR DIRECTO CON printf()
        // ==========================================
        // System.out.printf() aplica el mismo formato, pero imprime directo en consola.
        System.out.printf("Con printf -> Hola %s, tienes %d años.%n", nombre, edad);

        // ==========================================
        // 6. BLOQUES DE TEXTO (Text Blocks) + formatted() [Java 15+]
        // ==========================================
        // Ideal para mensajes multilínea, JSON, HTML o tickets.
        String ticket = """
                ==========================
                Cliente: %s
                Folio:   %05d
                Total:   $%,.2f
                ==========================
                """.formatted(nombre, folio, total);
        System.out.print(ticket);
    }
}