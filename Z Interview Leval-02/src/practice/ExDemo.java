package practice;

public class ExDemo {

	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println(c);
		} catch (ArithmeticException e) {
			// TODO Auto-generated catch block
		   System.out.println("Dont devide /by zero");
		}
	}

}
