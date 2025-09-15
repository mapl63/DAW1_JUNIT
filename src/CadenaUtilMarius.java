import java.util.*;

public class CadenaUtilMarius {

    // Método que verifica si una cadena es un palíndromo (se lee igual al derecho y al revés)
    public boolean esPalindromo(String texto) {
        // Verifica si el texto es null o si está vacío después de quitar espacios
        if (texto == null || texto.trim().isEmpty()) return false;

        // Limpia el texto:
        // - replaceAll("[^a-zA-Z]", "") elimina todos los caracteres que no sean letras (espacios, signos, números, etc.)
        // - toLowerCase() convierte todo el texto a minúsculas para hacer la comparación insensible a mayúsculas
        String limpiar = texto.replaceAll("[^a-zA-Z]", "").toLowerCase();

        // Invierte el texto limpio usando StringBuilder
        // - new StringBuilder(limpiar) crea un objeto modificable con el contenido del texto limpio
        // - reverse() invierte el orden de los caracteres
        // - toString() convierte el resultado de nuevo a String
        String reverso = new StringBuilder(limpiar).reverse().toString();

        // Compara el texto limpio original con su versión invertida
        // Si son iguales, el texto es un palíndromo
        return limpiar.equals(reverso);
    }

    // Método que invierte cualquier texto recibido
    public String Invertir(String texto) {
        // Si el texto es null, simplemente se retorna null
        if (texto == null) return null;

        // Invierte el texto usando StringBuilder y devuelve el resultado como String
        return new StringBuilder(texto).reverse().toString();
    }

    // Método que cuenta cuántas vocales contiene un texto (incluye vocales con tilde)
    public int contarVocales(String texto) {
        // Si el texto es null o está vacío (incluso solo espacios), no hay vocales que contar
        if (texto == null || texto.trim().isEmpty()) return 0;

        // Inicializa un contador de vocales
        int contador = 0;

        // Convierte el texto a minúsculas para que la comparación de caracteres no distinga mayúsculas
        texto = texto.toLowerCase();

        // Recorre cada carácter del texto
        for (char c : texto.toCharArray()) {
            // Si el carácter está dentro del conjunto de vocales (normales y acentuadas), incrementa el contador
            if ("aeiouáéíóú".indexOf(c) != -1) {
                contador++;
            }
        }

        // Devuelve la cantidad total de vocales encontradas
        return contador;
    }

    // Método que verifica si una cadena contiene solo letras (sin espacios, números ni símbolos)
    public boolean contieneSoloLetras(String texto) {
        // Si el texto es null o está vacío, devuelve false directamente
        if (texto == null || texto.trim().isEmpty()) return false;

        // Usa una expresión regular para comprobar que el texto contiene únicamente letras (a-z y A-Z)
        // matches("[a-zA-Z]+") retorna true solo si todos los caracteres son letras y hay al menos uno
        return texto.matches("[a-zA-Z]+");
    }

    // Método que cuenta cuántas consonantes tiene una cadena
    public int contarConsonantes(String texto) {
        if (texto == null || texto.trim().isEmpty()) return 0;

        int contador = 0;
        texto = texto.toLowerCase();  // Convierte a minúsculas para facilitar la comparación

        for (char c : texto.toCharArray()) {
            // Comprueba si el carácter es una letra entre a-z
            if (Character.isLetter(c)) {
                // Si no es una vocal, entonces es una consonante
                if ("aeiouáéíóú".indexOf(c) == -1) {
                    contador++;
                }
            }
        }

        return contador;
    }

    // Método que cuenta cuántas palabras hay en una cadena
    public int contarPalabras(String texto) {
        if (texto == null || texto.trim().isEmpty()) return 0;

        // Divide la cadena por uno o más espacios y cuenta el número de elementos
        String[] palabras = texto.trim().split("\\s+");
        return palabras.length;
    }

    // Método que verifica si una cadena contiene al menos un número
    public boolean contieneNumeros(String texto) {
        if (texto == null || texto.isEmpty()) return false;

        // Busca al menos un dígito del 0 al 9
        return texto.matches(".*\\d.*");
    }

    // Método que verifica si el texto está completamente en mayúsculas
    public boolean esMayuscula(String texto) {
        if (texto == null || texto.trim().isEmpty()) return false;

        // Verifica que el texto tenga al menos una letra y todas sean mayúsculas
        return texto.matches(".*[A-Z].*") && texto.equals(texto.toUpperCase());
    }

    // Elimina letras duplicadas del texto (mantiene orden de aparición)
    public String eliminarDuplicados(String texto) {
        if (texto == null) return null;  // Si el texto es null, devuelve null
        if (texto.isEmpty()) return texto;  // Si el texto está vacío, lo devuelve tal cual

        StringBuilder resultado = new StringBuilder();  // StringBuilder para construir el resultado
        char prev = texto.charAt(0);  // Guarda el primer carácter para comparación
        resultado.append(prev);       // Añade el primer carácter al resultado

        // Recorre desde el segundo carácter hasta el final
        for (int i = 1; i < texto.length(); i++) {
            char current = texto.charAt(i);  // Carácter actual en la posición i

            // Si el carácter actual es diferente al anterior
            if (current != prev) {
                resultado.append(current);  // Añade el carácter al resultado
                prev = current;             // Actualiza 'prev' al carácter actual para la siguiente comparación
            }
        }
        return resultado.toString();  // Devuelve el resultado como String
    }


    // Devuelve un mapa con la frecuencia de cada carácter
    public Map<Character, Integer> contarFrecuenciaCaracteres(String texto) {
        Map<Character, Integer> frecuencia = new HashMap<>();  // Crea un HashMap para guardar la frecuencia de cada carácter

        if (texto != null) {  // Solo si el texto no es null
            // Recorre cada carácter del texto
            for (char c : texto.toCharArray()) {
                // Si ya existe la clave 'c', obtiene su valor; si no, devuelve 0
                // Luego suma 1 y actualiza el valor para la clave 'c'
                frecuencia.put(c, frecuencia.getOrDefault(c, 0) + 1);
            }
        }

        return frecuencia;  // Devuelve el mapa con las frecuencias
    }

    // Invierte el orden de las palabras en una frase
    public String revertirPalabras(String texto) {
        if (texto == null || texto.trim().isEmpty()) return "";  // Si es null o solo espacios, devuelve cadena vacía

        String[] palabras = texto.trim().split("\\s+");  // Divide el texto en palabras usando espacios (uno o más) como separador
        StringBuilder resultado = new StringBuilder();   // Crea StringBuilder para el resultado

        // Recorre el array de palabras desde el final hasta el principio
        for (int i = palabras.length - 1; i >= 0; i--) {
            resultado.append(palabras[i]).append(" ");  // Añade la palabra y un espacio al resultado
        }

        return resultado.toString().trim();  // Devuelve el resultado quitando espacios al inicio y final
    }

    // Verifica si el texto es palíndromo usando Queue y Stack
    public boolean esColaPalindroma(String texto) {
        if (texto == null || texto.trim().isEmpty()) return false;  // Si texto es null o vacío, devuelve false

        Queue<Character> cola = new LinkedList<>();  // Crea una cola para almacenar caracteres en orden normal
        Stack<Character> pila = new Stack<>();       // Crea una pila para almacenar caracteres en orden inverso

        // Limpia el texto eliminando todo lo que no sea letra y pasa a minúsculas
        String limpio = texto.replaceAll("[^a-zA-Z]", "").toLowerCase();

        // Añade cada carácter limpio a la cola y a la pila
        for (char c : limpio.toCharArray()) {
            cola.add(c);   // Encola el carácter (al final de la cola)
            pila.push(c);  // Apila el carácter (en la cima de la pila)
        }

        // Mientras la cola no esté vacía
        while (!cola.isEmpty()) {
            // Compara el primer elemento de la cola con el tope de la pila
            // Si no coinciden, no es palíndromo
            if (!cola.poll().equals(pila.pop())) {
                return false;
            }
        }

        return true;  // Si todos los caracteres coinciden, es palíndromo
    }

}
