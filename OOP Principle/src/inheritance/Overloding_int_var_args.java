package inheritance;

public class Overloding_int_var_args {
	public void m1(int a) {
		System.out.println("genaral metod");
	}
	public void m1(int...a) {
		System.out.println("Var-args Method");
	}
	
	public static void main(String[] args) {
		Overloding_int_var_args o=new Overloding_int_var_args();
		 o.m1(10);//general method
	     o.m1();//var args method
	     o.m1(10,20);//Var_args method

	}

}
