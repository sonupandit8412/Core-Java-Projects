package static_non_Static_Excution_OOP;

public class Ex {

	int i=0;
	{
		m1();               //0
		System.out.println("First instsnce block");
	}
	Ex(){
		m1();
		System.out.println("Constructor");
	}
	
	public static void main(String[] args) {
		Ex e=new Ex();
		e.m1();
		System.out.println("main method..!");
	}
	
	public void m1() {
		int j=20;
		System.out.println(j);
	}
	{
		System.out.println("Second instance block");
	}
	

}
