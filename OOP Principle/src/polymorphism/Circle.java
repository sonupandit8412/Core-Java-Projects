package polymorphism;

public class Circle implements Shape {
   private double redius;
   
   public Circle(double radius) {
	   this.redius=radius;
   }
   
   public void area() {
	   System.out.println("Circle area: "+3.14*redius*redius);
   }
   public void perimeter() {
	   System.out.println("Circle Perimeter: "+2*3.14*redius);
   }
   public void printR() {
	   System.out.println(redius);
   }
}
