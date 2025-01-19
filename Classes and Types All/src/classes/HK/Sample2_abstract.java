package classes.HK;

public class Sample2_abstract extends Example2 {

	static int b=30;
	int y=40;
	
	static {
		System.out.println("Sample SB");
	}
	
	{
		System.out.println("Sample NSB");
	}
	
	Sample2_abstract(){
		System.out.println("Sample Constructor");
	}
	
	static void m4() {
		System.out.println("Sample SM");
	}
	
	void m5() {
		System.out.println("Sample NSM");
	}
	void m1() {
		System.out.println("m1 in Sample");
	}
	
	
	public static void main(String[] args) {
		System.out.println("\nSample Main");
		
		System.out.println("a: "+a);
		System.out.println("b: "+b);
		m2();
		m4();
		
		System.out.println();
		
		Sample2_abstract s=new Sample2_abstract();
		System.out.println("x: "+s.x);
		System.out.println("y: "+s.y);
		s.m1();
		s.m2();
		s.m5();

	}

}















