// Clase abstracta Figuras que define un contrato para calcular área
public abstract class Figuras {
    // Método abstracto que debe ser implementado por las subclases para calcular el área
    public abstract double area();
}

// Clase Rectangle que extiende Figuras y representa un rectángulo
class Rectangle extends Figuras {
    private double width;   // Ancho del rectángulo
    private double height;  // Alto del rectángulo

    // Constructor que inicializa ancho y alto
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Implementación del método area para el rectángulo (ancho * alto)
    @Override
    public double area() {
        return width * height;
    }
}

// Clase Circle que extiende Figuras y representa un círculo
class Circle extends Figuras {
    private double radius;  // Radio del círculo

    // Constructor que inicializa el radio
    public Circle(double radius) {
        this.radius = radius;
    }

    // Implementación del método area para el círculo (π * radio²)
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

// Clase Triangle que extiende Figuras y representa un triángulo
class Triangle extends Figuras {
    private double base;    // Base del triángulo
    private double height;  // Altura del triángulo

    // Constructor que inicializa base y altura
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Implementación del método area para el triángulo (0.5 * base * altura)
    @Override
    public double area() {
        return 0.5 * base * height;
    }
}
