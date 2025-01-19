package anonymous_inner_class;

interface A{
	
}
public class B {
		static A a1=new A() {};
		A a2=new A() {};
	
	static void m1() {
	A a3=new A() {};
	}
	void m4(A a) {
		
	}
	public static void main(String[]args) {
		System.out.println("Main ........");
		A a5=new A() {};
		new A() {};
		
		//a5.m4(a5);
		//m4(new A() {});
	}
}
