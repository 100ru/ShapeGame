

public class Parallelogram extends TwoDShape {
	 private double base, height, side;

	    public Parallelogram(double base, double height, double side) {
	        super("Parallelogram");
	        this.base = base;
	        this.height = height;
	        this.side = side;
	    }

	@Override
	public double printArea() {
		// TODO Auto-generated method stub
		return base *height;
	}

	@Override
	public double printPerimeter() {
		// TODO Auto-generated method stub
		return 2 * (base + side);
	}


}

