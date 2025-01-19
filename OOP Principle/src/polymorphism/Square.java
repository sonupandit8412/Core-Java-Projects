package polymorphism;

public class Square implements Shape {
	private double s;
	
	public Square(double s) {
		this.s=s;
	}
    public void area() {
    	System.out.println("Square Area: "+s*s);
    }
    public void perimeter() {
    	System.out.println("Square parimeter: "+4*s);
    }
    public void printS() {
    System.out.println("S: "+s);
  }
}
