package static_non_Static_Excution_OOP;

class Example_mix{
	static int a=m1();
	
	static {
		System.out.println("Example SB");
	}
	int x=m2();
	{
		System.out.println("Example NSB");
	}
	Example_mix(){
		System.out.println("Example constructor");
	}
	static int m1() {
		System.out.println("Example SV created");
		return 10;
	}
	int m2() {
		System.out.println("Example NSV created");
		return 20;
	}
	void abc() {
		System.out.println("Example abc");
	}
	void bbc() {
		System.out.println("Example BBC");
	}
}

public class Sample_mix extends Example_mix {

static int b=m3();
	
	static {
		System.out.println("Sample SB");
	}
	int y=m4();
	{
		System.out.println("Sample NSB");
	}
	Sample_mix(){
		System.out.println("Sample constructor");
	}
	static int m3() {
		System.out.println("Sample SV created");
		return 30;
	}
	int m4() {
		System.out.println("Sample NSV created");
		return 40;
	}
	void abc() {
		System.out.println("Sample abc");
	}
	void bbc() {
		System.out.println("Sample BBC");
	}
	
	public static void main(String[] args) {
		Sample_mix s=new Sample_mix();
        s.abc();
        s.bbc();
	}
}
