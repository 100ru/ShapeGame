

public abstract class Shape {
	 protected String name;
	public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public abstract void printDetails();

    // 2D shapes: area & perimeter
    // 3D shapes: volume & surface area


}
