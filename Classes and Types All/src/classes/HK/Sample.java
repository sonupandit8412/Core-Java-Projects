          //Final method Override//

package classes.HK;

class Example{
	void m1() {
		System.out.println("Example m1");
	}
    void m2() {
		System.out.println("Example m2");
	}
	void m3() {
		System.out.println("Example m3");
	}	
}

public class Sample extends Example{

	void m1() {
		System.out.println("Sample m1");
	}
	final void m2() {
		System.out.println("Sample m2");
	}
	
	
	public final static void main(String[] args) {
		Sample s=new Sample();
		s.m1();
		s.m2();

	}

}
