

public class Trapezium extends TwoDShape{
	 private double a, b, c, d, height;

	    public Trapezium(double a, double b, double c, double d, double height) {
	        super("Trapezium");
	        this.a = a; this.b = b;
	        this.c = c; this.d = d;
	        this.height = height;
	    }
	@Override
	public double printArea() {
		// TODO Auto-generated method stub
		return ((a + b) / 2) * height;
	}

	@Override
	public double printPerimeter() {
		// TODO Auto-generated method stub
		return a + b + c + d;
	}

	
	 

}
