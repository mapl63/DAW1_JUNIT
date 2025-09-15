// Importa las anotaciones y métodos necesarios de JUnit 5
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Clase de pruebas para la clase CadenaUtilMarius
class CadenaUtilTest {

    // Instancia de la clase a probar
    private CadenaUtilMarius cadenaUtil;

    // Este método se ejecuta antes de cada prueba para inicializar el objeto
    @BeforeEach
    void setUp() {
        cadenaUtil = new CadenaUtilMarius();  // Se crea una nueva instancia antes de cada test
    }

    // ================================
    // PRUEBAS PARA MÉTODO esPalindromo
    // ================================

    // Pruebas con casos típicos que sí son palíndromos
    @Test
    public void testPalindromo_Tipico() {
        assertTrue(cadenaUtil.esPalindromo("Anita lava la tina"));  // Frase palíndroma con espacios
        assertTrue(cadenaUtil.esPalindromo("La ruta natural"));     // Palíndromo con mayúsculas y espacios
        assertTrue(cadenaUtil.esPalindromo("Reconocer"));           // Palabra palíndroma simple
    }

    // Casos límite (texto vacío, nulo, espacios)
    @Test
    public void testPalindromo_CasosLimite() {
        assertFalse(cadenaUtil.esPalindromo(""));       // Cadena vacía
        assertTrue(cadenaUtil.esPalindromo("a"));       // Un solo carácter es palíndromo
        assertFalse(cadenaUtil.esPalindromo(" "));      // Solo espacio en blanco
        assertFalse(cadenaUtil.esPalindromo(null));     // Texto nulo
    }

    // Pruebas con frases que claramente no son palíndromos
    @Test
    public void testPalindromo_Negativo() {
        assertFalse(cadenaUtil.esPalindromo("Hola que tal"));   // Frase no palíndroma
        assertFalse(cadenaUtil.esPalindromo("Java"));           // Palabra común no palíndroma
        assertFalse(cadenaUtil.esPalindromo("un palindromo"));  // Frase que no es palíndroma aunque lo diga
    }

    // ==========================
    // PRUEBAS PARA MÉTODO Invertir
    // ==========================

    // Casos típicos: texto normal, números, frases
    @Test
    public void testInvertir_Tipico() {
        assertEquals("aloh", cadenaUtil.Invertir("hola"));           // Palabra invertida
        assertEquals("odnum aloH", cadenaUtil.Invertir("Hola mundo")); // Frase invertida
        assertEquals("54321", cadenaUtil.Invertir("12345"));         // Números
    }

    // Casos límite: texto vacío, nulo, espacio, un solo carácter
    @Test
    public void testInvertir_CasosLimite() {
        assertEquals("", cadenaUtil.Invertir(""));      // Cadena vacía
        assertEquals(" ", cadenaUtil.Invertir(" "));    // Espacio
        assertEquals("a", cadenaUtil.Invertir("a"));    // Un solo carácter
        assertNull(cadenaUtil.Invertir(null));          // Texto nulo
    }

    // ===================================
    // PRUEBAS PARA MÉTODO contarVocales
    // ===================================

    // Casos normales con varias vocales, diferentes formatos
    @Test
    public void testContarVocales_Tipico() {
        assertEquals(5, cadenaUtil.contarVocales("aeiou"));        // Todas las vocales
        assertEquals(5, cadenaUtil.contarVocales("AEIOU"));        // Mayúsculas
        assertEquals(4, cadenaUtil.contarVocales("Hola mundo"));   // Mezcla de letras
        assertEquals(0, cadenaUtil.contarVocales("bcdfg"));        // Ninguna vocal
    }

    // Casos límite: vacío, espacios, nulo
    @Test
    public void testContarVocales_CasosLimite() {
        assertEquals(0, cadenaUtil.contarVocales(""));      // Cadena vacía
        assertEquals(0, cadenaUtil.contarVocales(" "));     // Solo espacios
        assertEquals(0, cadenaUtil.contarVocales(null));    // Texto nulo
    }

    // Casos negativos: texto sin ninguna vocal
    @Test
    public void testContarVocales_Negativo() {
        assertEquals(0, cadenaUtil.contarVocales("xyz"));        // Letras sin vocales
        assertEquals(0, cadenaUtil.contarVocales("tyghjk"));     // Otra combinación sin vocales
    }

    // ========================================
    // PRUEBAS PARA MÉTODO contieneSoloLetras
    // ========================================

    // Casos típicos que contienen solo letras
    @Test
    public void testContieneSoloLetras_Tipico() {
        assertTrue(cadenaUtil.contieneSoloLetras("HOlaMjundo"));         // Letras con mayúsculas y minúsculas
        assertTrue(cadenaUtil.contieneSoloLetras("abcdefgHIJKLMN"));     // Letras continuas
    }

    // Casos límite: vacío, nulo, espacio
    @Test
    public void testContieneSoloLetras_CasosLimite() {
        assertFalse(cadenaUtil.contieneSoloLetras(""));      // Vacío
        assertFalse(cadenaUtil.contieneSoloLetras(" "));     // Solo espacio
        assertFalse(cadenaUtil.contieneSoloLetras(null));    // Nulo
    }

    // Casos negativos: texto con números, espacios, símbolos
    @Test
    public void testContieneSoloLetras_Negativo() {
        assertFalse(cadenaUtil.contieneSoloLetras("Hola123"));     // Letras y números
        assertFalse(cadenaUtil.contieneSoloLetras("Hola mundo"));  // Letras y espacio
        assertFalse(cadenaUtil.contieneSoloLetras("Hola!"));       // Letras y símbolo
        assertFalse(cadenaUtil.contieneSoloLetras("12345"));       // Solo números
        assertFalse(cadenaUtil.contieneSoloLetras(""));            // Vacío (repetido para asegurar comportamiento)
    }

    // ========================================
    // PRUEBAS PARA MÉTODO contarPalabras
    // ========================================
    @Test
    public void testContarPalabras_Tipico() {
        assertEquals(3, cadenaUtil.contarPalabras("Hola mundo bonito"));  // 3 palabras
        assertEquals(5, cadenaUtil.contarPalabras("Uno dos tres cuatro cinco"));  // 5 palabras
    }

    @Test
    public void testContarPalabras_CasosLimite() {
        assertEquals(0, cadenaUtil.contarPalabras(""));       // Vacío
        assertEquals(0, cadenaUtil.contarPalabras("   "));    // Solo espacios
        assertEquals(1, cadenaUtil.contarPalabras("Hola"));   // Una sola palabra
        assertEquals(0, cadenaUtil.contarPalabras(null));     // Nulo
    }

    // ========================================
    // PRUEBAS PARA MÉTODO contieneNumeros
    // ========================================
    @Test
    public void testContieneNumeros_Tipico() {
        assertTrue(cadenaUtil.contieneNumeros("Hola123"));   // Mezcla de letras y números
        assertTrue(cadenaUtil.contieneNumeros("12345"));     // Solo números
    }

    @Test
    public void testContieneNumeros_Negativo() {
        assertFalse(cadenaUtil.contieneNumeros("Hola mundo"));  // Sin números
        assertFalse(cadenaUtil.contieneNumeros("abcdef"));      // Solo letras
    }

    @Test
    public void testContieneNumeros_CasosLimite() {
        assertFalse(cadenaUtil.contieneNumeros(""));        // Vacío
        assertFalse(cadenaUtil.contieneNumeros(null));      // Nulo
    }

    // ========================================
    // PRUEBAS PARA MÉTODO esMayuscula
    // ========================================
    @Test
    public void testEsMayuscula_Tipico() {
        assertTrue(cadenaUtil.esMayuscula("HOLA MUNDO"));   // Todo en mayúsculas
        assertTrue(cadenaUtil.esMayuscula("JAVA"));         // Solo letras mayúsculas
    }

    @Test
    public void testEsMayuscula_CasosLimite() {
        assertFalse(cadenaUtil.esMayuscula(""));       // Vacío
        assertFalse(cadenaUtil.esMayuscula(" "));      // Solo espacio
        assertFalse(cadenaUtil.esMayuscula(null));     // Nulo
    }

    @Test
    public void testEsMayuscula_Negativo() {
        assertFalse(cadenaUtil.esMayuscula("Hola"));         // Mezcla mayúscula y minúscula
        assertFalse(cadenaUtil.esMayuscula("hola"));         // Solo minúsculas
        assertFalse(cadenaUtil.esMayuscula("1234"));         // Solo números
        assertFalse(cadenaUtil.esMayuscula("!@#$"));         // Solo símbolos
    }

    // ========================================
// PRUEBAS PARA MÉTODO eliminarDuplicados
// ========================================
    @Test
    public void testEliminarDuplicados_Tipico() {
        assertEquals("hola mundo", cadenaUtil.eliminarDuplicados("hola mundo")); // Sin duplicados repetidos en orden
        assertEquals("hola mundo", cadenaUtil.eliminarDuplicados("hoolaa muundoo")); // Letras repetidas eliminadas
        assertEquals("abc", cadenaUtil.eliminarDuplicados("aaabbbccc"));          // Repeticiones consecutivas
    }

    @Test
    public void testEliminarDuplicados_CasosLimite() {
        assertEquals("", cadenaUtil.eliminarDuplicados(""));      // Cadena vacía
        assertEquals(" ", cadenaUtil.eliminarDuplicados(" "));    // Un espacio
        assertNull(cadenaUtil.eliminarDuplicados(null));          // Texto nulo
    }

    // ========================================
// PRUEBAS PARA MÉTODO contarFrecuenciaCaracteres
// ========================================
    @Test
    public void testContarFrecuenciaCaracteres_Tipico() {
        var freq = cadenaUtil.contarFrecuenciaCaracteres("hello");
        assertEquals(1, freq.get('h'));
        assertEquals(1, freq.get('e'));
        assertEquals(2, freq.get('l'));
        assertEquals(1, freq.get('o'));
    }

    @Test
    public void testContarFrecuenciaCaracteres_CasosLimite() {
        assertTrue(cadenaUtil.contarFrecuenciaCaracteres("").isEmpty());    // Cadena vacía
        assertTrue(cadenaUtil.contarFrecuenciaCaracteres(null).isEmpty());  // Texto nulo (puede devolver mapa vacío)
    }

    // ========================================
// PRUEBAS PARA MÉTODO revertirPalabras
// ========================================
    @Test
    public void testRevertirPalabras_Tipico() {
        assertEquals("mundo Hola", cadenaUtil.revertirPalabras("Hola mundo"));         // Dos palabras invertidas
        assertEquals("bonito mundo Hola", cadenaUtil.revertirPalabras("Hola mundo bonito")); // Tres palabras invertidas
    }

    @Test
    public void testRevertirPalabras_CasosLimite() {
        assertEquals("", cadenaUtil.revertirPalabras(""));         // Cadena vacía
        assertEquals("", cadenaUtil.revertirPalabras("    "));     // Solo espacios
        assertEquals("", cadenaUtil.revertirPalabras(null));       // Texto nulo
        assertEquals("Hola", cadenaUtil.revertirPalabras("Hola")); // Una palabra (sin cambio)
    }

    // ========================================
// PRUEBAS PARA MÉTODO esColaPalindroma
// ========================================
    @Test
    public void testEsColaPalindroma_Tipico() {
        assertTrue(cadenaUtil.esColaPalindroma("Anita lava la tina"));  // Palíndromo con espacios y mayúsculas
        assertTrue(cadenaUtil.esColaPalindroma("Reconocer"));           // Palabra palíndroma
    }

    @Test
    public void testEsColaPalindroma_CasosLimite() {
        assertFalse(cadenaUtil.esColaPalindroma(null));    // Texto nulo
        assertFalse(cadenaUtil.esColaPalindroma(""));      // Cadena vacía
        assertFalse(cadenaUtil.esColaPalindroma("   "));   // Solo espacios
    }

    @Test
    public void testEsColaPalindroma_Negativo() {
        assertFalse(cadenaUtil.esColaPalindroma("Hola mundo"));       // No es palíndromo
        assertFalse(cadenaUtil.esColaPalindroma("Java es genial"));   // No es palíndromo
    }

}
