import java.util.ArrayList;  // Importa la clase ArrayList para usar listas dinámicas
import java.util.List;       // Importa la interfaz List

public class PrimeUtils {    // Clase pública llamada PrimeUtils para utilidades relacionadas con números primos

    // Método estático que verifica si un número es primo
    public static boolean isPrime(int number) {
        if (number <= 1) {          // Los números <= 1 no son primos
            return false;           // Retorna falso para esos casos
        }
        // Bucle desde 2 hasta la raíz cuadrada de 'number'
        // Si 'number' es divisible por algún 'i' en ese rango, no es primo
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {  // Si el residuo de dividir 'number' entre 'i' es 0
                return false;       // Entonces 'number' no es primo
            }
        }
        return true;  // Si no se encontró ningún divisor, 'number' es primo
    }

    // Método estático que genera una lista con los primeros 'n' números primos
    public static List<Integer> generatePrimes(int n) {
        List<Integer> primes = new ArrayList<>();  // Crea una lista vacía para almacenar los primos
        int count = 0;      // Contador de números primos encontrados
        int number = 2;     // Comienza a buscar desde el número 2 (primer primo)
        // Mientras no se hayan encontrado 'n' primos
        while (count < n) {
            if (isPrime(number)) {   // Si el número actual es primo
                primes.add(number);  // Se añade a la lista de primos
                count++;             // Se incrementa el contador
            }
            number++;   // Se pasa al siguiente número a evaluar
        }
        return primes;  // Devuelve la lista con los primeros 'n' números primos
    }

    // Método estático que cuenta cuántos números primos hay en un rango entre 'start' y 'end' (ambos incluidos)
    public static int countPrimesInRange(int start, int end) {
        int count = 0;  // Contador de primos en el rango
        // Recorre todos los números desde 'start' hasta 'end'
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {  // Si el número 'i' es primo
                count++;      // Incrementa el contador
            }
        }
        return count;  // Retorna el total de números primos encontrados en el rango
    }
}
