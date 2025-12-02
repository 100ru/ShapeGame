

public class Cone  extends ThreeDShape{
	 private double r, h;

	    public Cone(double r, double h) {
	        super("Cone");
	        this.r = r; this.h = h;
	    }

		@Override
		public double printVolume() {
			// TODO Auto-generated method stub
			return (Math.PI * r * r * h) / 3;
		}

		@Override
		public double printLSA() {
			// TODO Auto-generated method stub
			double l= Math.sqrt(r*r + h*h);
			return Math.PI*r*l;
		}

		@Override
		public double printTSA() {
			// TODO Auto-generated method stub
			double slant= Math.sqrt(r*r + h*h);
			return Math.PI * r * (r + slant);
		}

	
		 

}

