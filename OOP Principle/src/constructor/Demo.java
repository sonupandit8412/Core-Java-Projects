package constructor;

class A{
		int x=10;
	}
	class B extends A{
		int y=20;
	}
	class C extends B{
		int z=30;
	}
	class D{
		
	}

public class Demo {

	public static void main(String[] args) {
		A a=new C();
		A a1=new A();
		A a2=new B();
	//	A a3=new D();
		System.out.println(a.x);
		
		B b1=(B)(C)(A)(B)a;
		System.out.println(b1.x);
		System.out.println(b1.y);
	//	System.out.println(b1.z);
		System.out.println();
		
	//	B b2=(C)(B)(D)(C)(B) a2;
		
	//	B b3=(C)(B)(Object)d;

	}

}
