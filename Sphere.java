

public class Sphere extends ThreeDShape {
	private double r;

    public Sphere(double r) {
        super("Sphere");
        this.r = r;
    }

	@Override
	public double printVolume() {
		// TODO Auto-generated method stub
		return (4.0/3.0) * Math.PI * r * r * r;
	}

	@Override
	public double printLSA() {
		// TODO Auto-generated method stub
		return 4*3.14*r*r;
	}

	@Override
	public double printTSA() {
		// TODO Auto-generated method stub
		return 4*Math.PI*r*r;
	}

	 

}

