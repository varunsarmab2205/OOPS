abstract class Shape {
    // Abstract methods
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
}

// Subclass Circle
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

// Subclass Triangle
class Triangle extends Shape {
    private double sideA, sideB, sideC;
    private double base, height; // Needed for area using 1/2*b*h

    public Triangle(double sideA, double sideB, double sideC, double base, double height) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        // Using 1/2 * base * height
        return 0.5 * base * height;
    }

    @Override
    public double calculatePerimeter() {
        // Sum of all sides
        return sideA + sideB + sideC;
    }
}

// 
