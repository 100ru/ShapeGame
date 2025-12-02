 

public class cube extends ThreeDShape {
	private double side;
	 
	public cube(double side) {
		super("cube");
		// TODO Auto-generated constructor stub
		this.side=side;
	}
	@Override
	public double printVolume() {
		// TODO Auto-generated method stub
		return side * side * side;
	}
	@Override
	public double printLSA() {
		// TODO Auto-generated method stub
		return 4*side*side;
	}
	@Override
	public double printTSA() {
		// TODO Auto-generated method stub
		return 6 * side * side;
	}

	 

}

