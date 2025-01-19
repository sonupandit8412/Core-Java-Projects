package classes.HK;

public abstract class Example2 {

    abstract void m1();
	
	static int a=10;
	int x=20;
	
	static {
		System.out.println("Example sb");
	}
	{
		System.out.println("Example NSB");
	}
	
	Example2(){
		System.out.println("Example Constructor");
	}
	static void m2() {
		System.out.println("Example SM");
	}
	static void m3() {
		System.out.println("Example NSM");
	}
	
	
	
	public static void main(String[] args) {
		System.out.println("Example main");
		System.out.println("a: "+a);
		m2();
		
		//Example2 e2=new Example2();
		//System.out.println(e.x);
		m3();

	}

}



