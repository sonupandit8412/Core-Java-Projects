package practice;

public class ExceptionDemo {

	public static void main(String[] args) {
		try {
		int a=Integer.parseInt(args[0]);
		int b=Integer.parseInt(args[1]);
		int c=a/b;
		System.out.println(c);
		}
		catch(ArithmeticException e){
			System.out.println("Dont devide /by zerro");
		}
	}

}
