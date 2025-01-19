package polymorphism;

public class RP {

	public static void main(String[] args) {
		/*
		 * //normal object execution Rectangle r=new Rectangle(10,20); r.area(); //
		 * r.perimeter(); r.printLB();
		 * 
		 * Square s=new Square(10); s.area(); // s.perimeter(); s.printS();
		 * 
		 * Circle c=new Circle(7); c.area(); c.perimeter(); c.printR();
		 */
		
		//Upcasting
		Shape s;
		s=new Rectangle(10,20);
		s.area();
		s.perimeter();
		((Rectangle) s).printLB();
		
		System.out.println();
		s=new Square(10);
		s.area();
		s.perimeter();
		((Square) s).printS();
		
		System.out.println();
		s=new Circle(7);
		s.area();
		s.perimeter();
		((Circle)s).printR();

	}

}




