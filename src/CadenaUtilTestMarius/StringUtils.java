public class StringUtils {  // Clase pública llamada StringUtils con métodos utilitarios para strings

    // Método estático que verifica si una cadena es nula o está vacía
    public static boolean isEmpty(String str) {
        // Retorna true si la cadena es null o si está vacía ("")
        return str == null || str.isEmpty();
    }

    // Método estático que invierte una cadena de texto
    public static String reverse(String str) {
        if (str == null) {  // Si la cadena es null, devuelve null
            return null;
        }
        // Usa StringBuilder para invertir la cadena y la convierte de nuevo a String
        return new StringBuilder(str).reverse().toString();
    }

    // Método estático que concatena dos cadenas
    public static String concat(String str1, String str2) {
        // Si la primera cadena es null, la reemplaza por cadena vacía
        if (str1 == null) {
            str1 = "";
        }
        // Si la segunda cadena es null, la reemplaza por cadena vacía
        if (str2 == null) {
            str2 = "";
        }
        // Retorna la concatenación de las dos cadenas
        return str1.concat(str2);
    }

    // Método estático que cuenta cuántas veces aparece un carácter en una cadena
    public static int countOccurrences(String str, char ch) {
        if (str == null) {  // Si la cadena es null, retorna 0
            return 0;
        }
        int count = 0;  // Contador de apariciones del carácter
        // Recorre la cadena convirtiéndola a array de caracteres
        for (char c : str.toCharArray()) {
            if (c == ch) {  // Si el carácter actual es igual al buscado
                count++;    // Incrementa el contador
            }
        }
        return count;  // Retorna el total de apariciones
    }
}
