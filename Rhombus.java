

public class Rhombus extends TwoDShape{
	 private double d1, d2, side;

	    public Rhombus(double d1, double d2, double side) {
	        super("Rhombus");
	        this.d1 = d1;
	        this.d2 = d2;
	        this.side = side;
	    }

	@Override
	public double printArea() {
		// TODO Auto-generated method stub
		 return (d1 * d2) / 2;
	}

	@Override
	public double printPerimeter() {
		// TODO Auto-generated method stub
		return 4 * side;
	}


	 

}
