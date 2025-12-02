 

public class triangle extends TwoDShape {
    private double a, b, c;

    public triangle(double a, double b, double c) {
        super("Triangle");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Validate triangle inequality
    private boolean isValid() {
        return a + b > c && a + c > b && b + c > a && a > 0 && b > 0 && c > 0;
    }

    @Override
    public double printArea() {
        if (!isValid()) return 0;
        double s = (a + b + c) / 2.0;
        // use Math.max to avoid tiny negative due to floating-point
        return Math.sqrt(Math.max(0.0, s * (s - a) * (s - b) * (s - c)));
    }

    @Override
    public double printPerimeter() {
        return isValid() ? (a + b + c) : 0;
    }

    @Override
    public void printDetails() {
        if (!isValid()) {
            System.out.println("Triangle: invalid side lengths (cannot form a triangle).");
            System.out.printf("Sides provided: a=%.2f, b=%.2f, c=%.2f%n", a, b, c);
        } else {
            super.printDetails(); // prints shape name, area and perimeter via TwoDShape
        }
    }
}

