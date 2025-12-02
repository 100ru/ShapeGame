 

public class Circle extends TwoDShape {
	private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }


	@Override
	public double printArea() {
		// TODO Auto-generated method stub
		return Math.PI * radius * radius;
	}

	@Override
	public double printPerimeter() {
		// TODO Auto-generated method stub
		return 2 * Math.PI * radius;
		
	}


	 

}
