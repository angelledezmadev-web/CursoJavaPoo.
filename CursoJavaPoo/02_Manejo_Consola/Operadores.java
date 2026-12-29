public class Operadores {

    public static void main(String[] args) {
        // ==========================================
        // 1. ASIGNACIÓN Y ASIGNACIÓN COMPUESTA
        // ==========================================
        // =   : asigna un valor a una variable.
        // +=, -=, *=, /=, %= : operan y reasignan en un solo paso.
        // &=, |=, ^=, <<=, >>=, >>>= : asignación compuesta a nivel de bits.
        int x = 10;
        x += 5;   // x = 15
        x -= 3;   // x = 12
        x *= 2;   // x = 24
        x /= 4;   // x = 6
        x %= 4;   // x = 2
        System.out.println("Asignación compuesta -> x = " + x);

        int mascara = 0b0101;
        mascara |= 0b0010;  // 0b0111 (7)
        mascara &= 0b0011;  // 0b0011 (3)
        mascara ^= 0b0001;  // 0b0010 (2)
        mascara <<= 1;      // 0b0100 (4)
        mascara >>= 1;      // 0b0010 (2)
        mascara >>>= 1;     // 0b0001 (1)
        System.out.println("Asignación bits -> mascara = " + mascara);

        // ==========================================
        // 2. ARITMÉTICOS (incluye concatenación en +)
        // ==========================================
        // +  : suma numérica (o concatena si al menos un lado es String).
        // -  : resta.
        // *  : multiplicación.
        // /  : división (entera si ambos son enteros; decimal si hay double/float).
        // %  : residuo / módulo de la división.
        int a = 17, b = 5;
        System.out.println("Aritméticos -> +:" + (a + b) + " -:" + (a - b)
                + " *:" + (a * b) + " /:" + (a / b) + " %:" + (a % b));
        System.out.println("División decimal -> " + (a / (double) b));

        // ==========================================
        // 3. UNARIOS
        // ==========================================
        // +u : signo positivo explícito.
        // -u : negación aritmética (cambia el signo).
        // ++ : incremento en 1 (pre-incremento ++v lee después; post-incremento v++ lee antes).
        // -- : decremento en 1 (pre-decremento --v lee después; post-decremento v-- lee antes).
        // ~  : complemento a uno bit a bit (invierte todos los bits).
        // !  : negación lógica (invierte un boolean).
        int u = 5;
        System.out.println("Unarios -> +u:" + (+u) + " -u:" + (-u) + " ~u:" + (~u));
        System.out.println("Post-incremento u++ -> " + (u++) + " (ahora u=" + u + ")");
        System.out.println("Pre-incremento  ++u -> " + (++u) + " (ahora u=" + u + ")");
        System.out.println("Post-decremento u-- -> " + (u--) + " (ahora u=" + u + ")");
        System.out.println("Pre-decremento  --u -> " + (--u) + " (ahora u=" + u + ")");

        boolean flag = true;
        System.out.println("Negación lógica !flag -> " + (!flag));

        // ==========================================
        // 4. RELACIONALES Y DE IGUALDAD
        // ==========================================
        // == : igual que (en objetos compara referencias, no contenido).
        // != : distinto de.
        // >  : mayor que.
        // <  : menor que.
        // >= : mayor o igual que.
        // <= : menor o igual que.
        int n1 = 10, n2 = 20;
        System.out.println("Relacionales -> ==:" + (n1 == n2) + " !=:" + (n1 != n2)
                + " >:" + (n1 > n2) + " <:" + (n1 < n2)
                + " >=:" + (n1 >= n2) + " <=:" + (n1 <= n2));

        // ==========================================
        // 5. LÓGICOS (cortocircuito vs no cortocircuito)
        // ==========================================
        // && : AND condicional (si el izquierdo es false, NO evalúa el derecho).
        // || : OR condicional  (si el izquierdo es true,  NO evalúa el derecho).
        // ^  : XOR lógico (true si ambos booleanos son distintos).
        boolean cond1 = true, cond2 = false;
        System.out.println("Lógicos -> &&:" + (cond1 && cond2)
                + " ||:" + (cond1 || cond2)
                + " ^:" + (cond1 ^ cond2));

        // Cortocircuito: evita división entre cero porque divisor != 0 es false.
        int divisor = 0;
        boolean seguro = (divisor != 0) && (10 / divisor > 1);
        System.out.println("Cortocircuito seguro -> " + seguro);

        // ==========================================
        // 6. A NIVEL DE BITS (BITWISE) Y DESPLAZAMIENTO
        // ==========================================
        // &   : AND bit a bit (1 solo si ambos bits son 1).
        // |   : OR bit a bit  (1 si al menos un bit es 1).
        // ^   : XOR bit a bit (1 si los bits son diferentes).
        // <<  : desplazamiento izquierda (rellena con 0; equivale a multiplicar por 2^k).
        // >>  : desplazamiento derecha con signo (conserva el bit de signo).
        // >>> : desplazamiento derecha sin signo (rellena con 0 a la izquierda).
        int p = 0b1100; // 12
        int q = 0b1010; // 10
        System.out.println("Bits -> &:" + (p & q) + " |:" + (p | q) + " ^:" + (p ^ q));
        int neg = -8;
        System.out.println("Desplazamientos -> 1<<2:" + (1 << 2)
                + " -8>>1:" + (neg >> 1)
                + " -8>>>1:" + (neg >>> 1));

        // ==========================================
        // 7. TERNARIO (CONDICIONAL)
        // ==========================================
        // condicion ? valorSiTrue : valorSiFalse
        int edad = 18;
        String acceso = (edad >= 18) ? "Permitido" : "Denegado";
        System.out.println("Ternario -> " + acceso);

        // ==========================================
        // 8. TIPO (instanceof) Y CASTING
        // ==========================================
        // instanceof : comprueba si un objeto es instancia de una clase/interfaz.
        // (Tipo)     : conversión explícita de tipo (casting).
        Object obj = "Hola Java";
        if (obj instanceof String texto) { // Pattern matching (Java 16+)
            System.out.println("instanceof -> longitud: " + texto.length());
        }
        double decimal = 9.75;
        int entero = (int) decimal; // Trunca a 9 (no redondea)
        System.out.println("Casting -> " + entero);

        // ==========================================
        // 9. REFERENCIA DE MÉTODOS Y LAMBDAS (resumen)
        // ==========================================
        // -> : operador lambda (expresiones funcionales).
        // :: : referencia a método (ej. String::toUpperCase).
        java.util.function.UnaryOperator<String> aMayus = String::toUpperCase;
        java.util.function.UnaryOperator<String> exclamacion = s -> s + "!";
        System.out.println(":: y -> -> " + exclamacion.apply(aMayus.apply("java")));
    }
}