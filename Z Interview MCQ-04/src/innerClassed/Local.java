package innerClassed;

public class Local {
	int x=1;
	void m1() {
		final int x=2;
		class B{
			int x=3;
			void m2() {
				System.out.println("In B m2 x: "+x);
				int x=4;
				System.out.println("In B m2 x: "+x);
				System.out.println(this.x);
				System.out.println(Local.this.x);
				System.out.println("___");
			}
		}//end B
		B b=new B();
		b.m2();
	}

	public static void main(String[] args) {
		Local a=new Local();
		a.m1();

	}

}
