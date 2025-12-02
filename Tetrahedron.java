

public class Tetrahedron extends ThreeDShape {
	private double side;

    public Tetrahedron(double side) {
        super("Tetrahedron");
        this.side = side;
    }

	@Override
	public double printVolume() {
		// TODO Auto-generated method stub
		return (side * side * side) / (6 * Math.sqrt(2));
	}

	@Override
	public double printLSA() {
		// TODO Auto-generated method stub
		return 3*Math.sqrt(3)*4*side*side;
	}

	@Override
	public double printTSA() {
		// TODO Auto-generated method stub
		return Math.sqrt(3) * side * side;
    }
	

	 

     

}

