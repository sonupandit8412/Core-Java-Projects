package non_Static_InnerClass;

public class Demo {

	static int a=10;
	int x=20;
	private int y=30;
	final int z=40;
	
	class A{
		void m1()
		{
			System.out.println(a);
			System.out.println(x);
			System.out.println(y);
			
		}
		public static void main(String[]args) {
			
		}
	}
	
}
