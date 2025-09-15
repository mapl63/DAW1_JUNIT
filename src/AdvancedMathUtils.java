public class AdvancedMathUtils {  // Clase pública para funciones matemáticas avanzadas

    // Método estático que calcula la potencia de un número (base^exponente)
    public static int power(int base, int exponent) {
        if (exponent < 0) {  // Si el exponente es negativo, lanza una excepción
            throw new IllegalArgumentException("Exponent cannot be negative");
        }
        int result = 1;  // Inicializa el resultado en 1 (cualquier número elevado a 0 es 1)
        // Multiplica 'base' por sí mismo 'exponent' veces
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;  // Devuelve el resultado de la potencia
    }

    // Método estático que calcula el factorial de un número entero no negativo
    public static int factorial(int n) {
        if (n < 0) {  // El factorial no está definido para números negativos
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        int result = 1;  // Inicializa resultado en 1 (0! y 1! son 1)
        // Multiplica result por todos los enteros desde 2 hasta n
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;  // Devuelve el factorial calculado
    }

    // Método estático que calcula la raíz cuadrada de un número
    public static double sqrt(double x) {
        if (x < 0) {  // La raíz cuadrada no está definida para números negativos
            throw new IllegalArgumentException("Square root is not defined for negative numbers");
        }
        return Math.sqrt(x);  // Usa la función Math.sqrt para calcular la raíz cuadrada
    }

    // Método estático que calcula el logaritmo base 10 de un número positivo
    public static double log(double x) {
        if (x <= 0) {  // El logaritmo no está definido para números <= 0
            throw new IllegalArgumentException("Logarithm is not defined for non-positive numbers");
        }
        return Math.log10(x);  // Usa Math.log10 para calcular el logaritmo en base 10
    }
}
