
public class FindArea {

	public static void main(String[] args) {
		Rectangle r=new Rectangle();
		r.l=12;
		r.b=13;
		r.findArea();
		System.out.println();
		
		Circle c=new Circle();
		c.r=7;
		c.PI=3.14;
		c.findArea();
		System.out.println();
		
		Squire s=new Squire();
		s.a=12;
		s.findArea();
		System.out.println();
		
		Triangle t=new Triangle();
		t.h=10;
		t.b=20;
		t.findArea();

	}

}
