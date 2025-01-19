package inheritance;

public class Demo_Overloding {

	public void m1() {
		System.out.println("no args");
	}
	public void m1(int a) {
		System.out.println("int args");
	}
	public void m1(double d) {
		System.out.println("Double argument");
	}
	public void m1(float f) {
		System.out.println("flote argument");
	}
	public static void main(String[] args) {
		Demo_Overloding d=new Demo_Overloding();
		d.m1();
		d.m1(10);
		d.m1(10.5);
		d.m1(10l);
	}
}
