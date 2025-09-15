public class ArrayUtils {  // Clase pública llamada ArrayUtils

    // Método estático que suma todos los elementos de un array de enteros
    public static int sum(int[] array) {
        int sum = 0;  // Variable para almacenar la suma, inicializada en 0
        for (int num : array) {  // Bucle que recorre cada número 'num' dentro del array
            sum += num;  // Suma el valor de 'num' a la variable 'sum'
        }
        return sum;  // Devuelve el resultado final de la suma
    }

    // Método estático que calcula el promedio (media) de los valores en un array
    public static double average(int[] array) {
        if (array.length == 0) {  // Si el array está vacío (sin elementos)
            return 0.0;           // Retorna 0.0 para evitar división por cero
        }
        // Llama al método sum para obtener la suma total y la divide por el tamaño del array
        return (double) sum(array) / array.length;
    }

    // Método estático que encuentra el valor máximo en un array de enteros
    public static int max(int[] array) {
        if (array.length == 0) {  // Si el array está vacío
            throw new IllegalArgumentException("Array cannot be empty");  // Lanza excepción porque no se puede encontrar máximo en un array vacío
        }
        int max = array[0];  // Inicializa 'max' con el primer elemento del array
        for (int i = 1; i < array.length; i++) {  // Recorre el array desde el segundo elemento
            if (array[i] > max) {  // Si el elemento actual es mayor que 'max'
                max = array[i];    // Actualiza 'max' con este nuevo valor mayor
            }
        }
        return max;  // Devuelve el valor máximo encontrado
    }

    // Método estático que encuentra el valor mínimo en un array de enteros
    public static int min(int[] array) {
        if (array.length == 0) {  // Si el array está vacío
            throw new IllegalArgumentException("Array cannot be empty");  // Lanza excepción porque no se puede encontrar mínimo en un array vacío
        }
        int min = array[0];  // Inicializa 'min' con el primer elemento del array
        for (int i = 1; i < array.length; i++) {  // Recorre el array desde el segundo elemento
            if (array[i] < min) {  // Si el elemento actual es menor que 'min'
                min = array[i];    // Actualiza 'min' con este nuevo valor menor
            }
        }
        return min;  // Devuelve el valor mínimo encontrado
    }
}
