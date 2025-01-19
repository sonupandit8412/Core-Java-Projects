/*Devlop a project explain all OPP(object orient programming)
  points by implementing abstraction,inheritance,polymorphism,
  and implementing run-time polymorphism(up casting/down casting)
  and its adwantages.
*/

package mix_opp_all;
//Shape.java
interface Shape {

	void area();
	void perameter();
}

//Rectangle.java
class Rectangle implements Shape{
	private double l;
	private double b;
	
	public Rectangle(double l,double b) {
		this.l=l;
		this.b=b;
	}
	public void area() {
		System.out.println("Rectangle Area: "+(l*b));
	}
	public void perameter() {
		System.out.println("Rectangle perameter: "+(2*(l*b)));
	}
	public void printLB() {
		System.out.println("l: "+l);
		System.out.println("b: "+b);
	}
}

//Square.java
class Square implements Shape{
	private double s;
	
	public Square(double s) {
		this.s=s;
	}
	public void area() {
		System.out.println("Square Area: "+s*s);
	}
	public void perameter() {
		System.out.println("Square Perameter: "+(4*s));
	}
	public void printS() {
		System.out.println("S: "+s);
	}
	
}

//Circle.java
class Circle implements Shape{
	private double r;
	public static final float PI=3.14f;
	
	public Circle(double r) {
		this .r=r;
	}
	public void area() {
		System.out.println("Circle Area: "+(PI*r*r));
	}
	public void perameter() {
		System.out.println("Circle Perameter: "+(2*PI*r));
	}
	public void printR() {
		System.out.println("r: "+r);
	}
}

//Test.java
public class Test{
	public static void main(String[]args) {
		//normal object excution
		Rectangle r=new Rectangle(10,20);
		r.area();
		r.perameter();
		r.printLB();
		System.out.println("-----------------------");
		
		Square sq=new Square(10);
		sq.area();
		sq.perameter();
		sq.printS();
		System.out.println("-----------------------");
		
		Circle c=new Circle(7);
		c.area();
		c.perameter();
		c.printR();
		System.out.println("-----------------------");
		
		//By using RunTime Polymorphism or upcasting
		Shape s;
		s=new Rectangle(10,20);
		s.area();
		s.perameter();
		//s.printLB();    //CE
		//By useing down casting
		((Rectangle)s).printLB();
		System.out.println("-----------------------");
		
		s=new Square(10);
		s.area();
		s.perameter();
		//s.printS();    //CE
		//By useing down casting
		((Square)s).printS();
		System.out.println("-----------------------");
		
		s=new Circle(7);
		s.area();
		s.perameter();
		//s.printR();    //CE
		//By useing down casting
		((Circle)s).printR();
		System.out.println("-----------------------");
		
		
	}
}

/*OUTPUT:-
-----------------------
Rectangle Area: 200.0
Rectangle perameter: 400.0
l: 10.0
b: 20.0
-----------------------
Square Area: 100.0
Square Perameter: 40.0
S: 10.0
-----------------------
Circle Area: 153.86000514030457
Circle Perameter: 43.96000146865845
r: 7.0
-----------------------
Rectangle Area: 200.0
Rectangle perameter: 400.0
l: 10.0
b: 20.0
-----------------------
Square Area: 100.0
Square Perameter: 40.0
S: 10.0
-----------------------
Circle Area: 153.86000514030457
Circle Perameter: 43.96000146865845
r: 7.0
-----------------------
*/















