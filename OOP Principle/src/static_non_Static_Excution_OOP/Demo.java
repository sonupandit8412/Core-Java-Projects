package static_non_Static_Excution_OOP;

public class Demo {
    
	static int a=10;
	static{
		System.out.println("a: "+a);
		System.out.println("b: "+getY());
	}
	public static void main(String[] args) {
		Demo d=new Demo();
		System.out.println("a: "+d.a);
		System.out.println("b: "+d.b);

	}
	static int getY() {
		return b;
	}
	static int b=20;
}
