package loop;

public class InnerTry {

	public static void main(String[] args) {
		try {
			System.out.println("In outer try");
			try {
				System.out.println("In inner try");
				System.out.println(10/0);
			}
			catch(ArithmeticException ae) {
				System.out.println("cAtch in inner class");
			}
			System.out.println("After inner try catch");
		}
		catch(ArithmeticException ae) {
			System.out.println(" in Outer catch");
		}
		System.out.println("After try catch");
	}

}
