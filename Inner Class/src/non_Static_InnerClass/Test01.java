package non_Static_InnerClass;

public class Test01 {

	public static void main(String[] args) {
		A a=new A();
		a.m3();
		System.out.println();
		
		A.B b=new A().new B();
		b.m1();
		b.m2();

	}

}
