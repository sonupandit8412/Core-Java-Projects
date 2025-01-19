package non_Static_InnerClass;

public class Sample {

	class B{
		void m1() {
			int a=10;
			int b=30;
			int c=a+b*a*b;
			System.out.println(c);
			System.out.println("B m1");
		}
	}
	void m2() {
		
		B b=new B();
		b.m1();
	}
	public static void main(String[]args) {
		//B b=new B();
		Sample.B b=new Sample().new B();
		b.m1();
		System.out.println("------");
		Sample s=new Sample();
		s.m2();
	}
}

