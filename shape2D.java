abstract class Shape2D {
    protected String name;

    public Shape2D(String name) {
        this.name = name;
    }

    // Abstract methods
    public abstract void draw();
    public abstract void resize(double scaleFactor);
}

// Subclass Rectangle2D
class Rectangle2D extends Shape2D {
    private double width;
    private double height;

    public Rectangle2D(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.printf("%s drawn with Width: %.2f, Height: %.2f\n", name, width, height);
    }

    @Override
    public void resize(double scaleFactor) {
        width *= scaleFactor;
        height *= scaleFactor;
        System.out.printf("%s resized by a factor of %.2f. New dimensions: Width: %.2f, Height: %.2f\n",
                name, scaleFactor, width, height);
    }
}

// Subclass Circle2D
class Circle2D extends Shape2D {
    private double radius;

    public Circle2D(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.printf("%s drawn with Radius: %.2f\n", name, radius);
    }

    @Override
    public void resize(double scaleFactor) {
        radius *= scaleFactor;
        System.out.printf("%s resized by a factor of %.2f. New radius: %.2f\n",
                name, scaleFactor, radius);
    }
}

// =========================================================================
// Main Class for Demonstration
// 