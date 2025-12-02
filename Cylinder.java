 

public class Cylinder  extends ThreeDShape{
	 private double r, h;

	    public Cylinder(double r, double h) {
	        super("Cylinder");
	        this.r = r;
	        this.h = h;
	    }

		@Override
		public double printVolume() {
			// TODO Auto-generated method stub
			 return Math.PI * r * r * h;
		}

		@Override
		public double printLSA() {
			// TODO Auto-generated method stub
			return 2*Math.PI*r*h;
		}

		@Override
		public double printTSA() {
			// TODO Auto-generated method stub
			return 2*Math.PI*r*(r+h) ;
		}

		 


}

