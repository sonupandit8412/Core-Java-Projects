package static_Inner_Class1;

public class Static_AllowModifiers {

	static int x=10;
	int y=20;
	final int e=30;
	private int r=40;
	protected int t=50;
	public int u=60;
	protected int i=70;
	//abstract  int j=80;
	
	static class A{
		public static void main(String[]args) {
			System.out.println(x);
			
			Static_AllowModifiers s=new Static_AllowModifiers();

			System.out.println(s.y);
			System.out.println(s.e);
			System.out.println(s.r);
			System.out.println(s.t);
			System.out.println(s.u);
			System.out.println(s.i);
			System.out.println(s.x);
			
		}
	}
	public static void main(String[]args) {
		A a=new A();
	}
}




















