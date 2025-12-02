

public class rectangle extends TwoDShape{
	private double length, width;
	 public rectangle(double length, double width) {
		 super("rectangle");
	        this.length = length;
	        this.width = width;
	    }
	 @Override
	 public double printArea() {
		// TODO Auto-generated method stub
		return length*width;
	 }
	 @Override
	 public double printPerimeter() {
		// TODO Auto-generated method stub
		return 2*(length+width);
	 }
	
	  
	 

}
