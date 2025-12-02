

public class Square extends TwoDShape {
	private double side;

    public Square(double side) {
        super("Square");
        this.side = side;
    }
	@Override
	public double printArea() {
		// TODO Auto-generated method stub
		return side*side;
		
	}

	@Override
	public double printPerimeter() {
		// TODO Auto-generated method stub
		return 4 * side;
		
	}

	 

}
