 

public class Cuboid extends ThreeDShape {
	private double l, w, h;
	public Cuboid(double length,double width,double height) {
		super("cuboid");
		// TODO Auto-generated constructor stub
		this.l=length;
		this.w=width;
		this.h=height;
		
	}
	@Override
	public double printVolume() {
		// TODO Auto-generated method stub
		return l*w*h ;
	}
	@Override
	public double printLSA() {
		// TODO Auto-generated method stub
		return 2*h*(l+w);
	}
	@Override
	public double printTSA() {
		// TODO Auto-generated method stub
		return 2*(l*w+w*h+h*l);
	}
	 

	

}

