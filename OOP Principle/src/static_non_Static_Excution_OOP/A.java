package static_non_Static_Excution_OOP;
//import java.lang.Object;
interface i1 {
	int a=10;
}
interface i2{
	int b=20;
}
class A implements i1,i2{
	
	public static void main(String[]args) {
		System.out.println("a: "+a);
		System.out.println("b: "+b);
	}
}
