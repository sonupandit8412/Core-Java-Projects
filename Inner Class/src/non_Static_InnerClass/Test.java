package non_Static_InnerClass;

public class Test {

	public static void main(String[] args) {
		//B b=new B();
		Sample.B b1=new Sample().new B();
		b1.m1();
		
		System.out.println("====");
		//Other way of creation
		Sample s=new Sample();
		Sample.B b2=s.new B();
		b2.m1();

	}

}
