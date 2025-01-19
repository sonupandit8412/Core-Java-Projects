package typeConversion;

class A{
	private int a;
	private int b;
	public static void m1() {
		System.out.println("Class A");
	}
	public A(int a, int b) {
		super();
		this.a = a;
		this.b = b;
	}
	@Override
	public String toString() {
		return "A [a=" + a + ", b=" + b + "]";
	}
	
}

class B extends A{
	private String name;
	public static void m2() {
		System.out.println("Class B");
	}
	public B(int a, int b, String name) {
		super(a, b);
		this.name = name;
	}
	@Override
	public String toString() {
		return super.toString()+"[name=" + name + "]";
	}
	
}

class C extends B{
	private String addr;
	public static void m3() {
		System.out.println("Class C");
	}
	public C(int a, int b, String name, String addr) {
		super(a, b, name);
		this.addr = addr;
	}
	@Override
	public String toString() {
		return super.toString()+"[addr=" + addr + "]";
	}
	
}

class D{
	public static void m4() {
		System.out.println("Class D");
	}
}



public class TypeCasting {

	public static void main(String[] args) {
	     A a=new C(10, 20, "Hyderabad", "Sonu");
	     System.out.println(a);
	     
	     A a1=new B(10,20,"dox");
	     B b=(B) a1;
	     System.out.println(b);
	}

}



















