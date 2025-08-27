package shape;

public class Circle {

	private float radius;
	
	public Circle(float radius) {
		this.setRadius(radius);
	}
	
	public float getRadius() {
		return this.radius;
	}
	
	public void setRadius(float value) {
		if(value < 0)
			throw new RuntimeException("Invalid parameter value: " + value);
		this.radius = value;
	}
	
	
}
