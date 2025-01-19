package innerClassed;

public class StaticInner {

	static {
		System.out.println("Outer Class Loaded");
	}
	StaticInner(){
		System.out.println("Outer class constructor");
	}
	
	static class A{
		static {
			System.out.println("Inner class Loaded");
		}
		A(){
			System.out.println("Inner class constructor");
		}
		static void m1() {
			System.out.println("Inner class static method");
		}
		void m2() {
			System.out.println("Inner class non-static method");
		}
		public static void main(String[] args) {
			System.out.println("Inner class main");
//			m1();
//			new A().m2();
			StaticInner.m3();
			StaticInner s=new StaticInner();
			s.m4();
		}
	}//end inner
	
	static void m3() {
		System.out.println("Outer class static method");
	}
	void m4() {
		System.out.println("Outer class non-static method");
	}
	public static void main(String[] args) {
		System.out.println("outer class main");
		StaticInner s=new StaticInner();

		A.m1();
		A a=new A();
		a.m2();

	}

}
