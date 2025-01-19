package demo.com;

class A{
	static int a=10;
	static int b=20;
	
	public void m1() {
		System.out.println(a+"  "+b);
	}
	
	static {
		System.out.println("Class A Executed");
	}
	
}
class B extends A{
		static int a=30;
		static int b=40;
		
		public void m1() {
			System.out.println(a+"  "+b);
		}
		
	static {
		System.out.println("Class B Executed");
	}
}

class C extends B{
	
		 int a=50;
		 int b=60;
		
		public void m1() {
			System.out.println(a+"  "+b);
		}
		
	static {
		System.out.println("Class C Executed");
	}
}

public class Demo {

	public static void main(String[] args) {
		C c=new C();
		c.m1();
	}
}
