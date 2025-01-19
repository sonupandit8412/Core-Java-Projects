package static_non_Static_Excution_OOP;

public class Parent {
	//int i=10;
	
	{
		m1();
		System.out.println("Parent instance variable...!");
	}
	
	Parent(){
		System.out.println("Constructr");
	}
	public static void main(String[]args) {
		Parent p=new Parent();
		System.out.println("Parent main...!");
	}
	public void m1() {
		System.out.println(j);
	}
	int j=20;

}
