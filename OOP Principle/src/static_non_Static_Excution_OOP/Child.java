package static_non_Static_Excution_OOP;

public class Child extends Parent{
	int x=30;
	
	{
		
		m2();
		System.out.println("Child Instance..");
	}
	Child(){
		m2();
		System.out.println("Child constructor");
	}
	public static void main(String[]args) {
		Child c=new Child();
		System.out.println("Child main...!");
	}
	public void m2() {
		System.out.println(y);
	}
	{
		//System.out.println(y);
	}
	{
		System.out.println("Child instance block2..");
	}
	int y=200;
}
