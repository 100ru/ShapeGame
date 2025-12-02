

public abstract class TwoDShape extends Shape {
	public TwoDShape(String name) {
        super(name);
    }
	public abstract double printArea();
	public abstract double printPerimeter();
	@Override
	public void printDetails() {
        System.out.println("Shape: " + name);
        System.out.println("Area: " + printArea());
        System.out.println("Perimeter: " + printPerimeter());
    }

}
