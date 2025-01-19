package static_non_Static_Excution_OOP;

public class Non_Static_Demo {

	
	int m1() {
		System.out.println("NSV x");
		return 50;
	}
	
	{
		System.out.println("NSBI");
	}
	int x=m1();
	Non_Static_Demo(){
		System.out.println("No-args constructor");
		x=80;
		y=90;
	}
	
	public static void main(String[] args) {
		System.out.println("main");
		Non_Static_Demo n=new Non_Static_Demo();
	}
	
	int y=m2();
	int m2() {
		System.out.println("NSV y");
		return 60;
	}
	{
		System.out.println("NSB2");
	}
/**/
}
