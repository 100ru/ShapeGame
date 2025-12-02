

public abstract class ThreeDShape extends Shape {
	public ThreeDShape(String name) {
		super(name);
		// TODO Auto-generated constructor stub
	}
	public abstract  double printVolume();
	public abstract double printLSA();
	public abstract double printTSA();
	@Override
	 public void printDetails() {
		 
	        System.out.println("Shape: " + name);
	        System.out.println("Surface Area: " + printVolume());
	        System.out.println("Surface Area: " + printLSA());
	        System.out.println("Volume: " + printTSA());
	      
	    }
}

