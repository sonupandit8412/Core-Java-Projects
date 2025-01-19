package innerClassed;

public class Sample {

	class B{
		void m1() {
			System.out.println("B m1");
		}
	}//end B
	void m2() {
		B b=this.new B();
		b.m1();
	}
	public static void main(String[] args) {
		Sample.B b=new Sample().new B();
		b.m1();
		new Sample().m2();

	}

}
