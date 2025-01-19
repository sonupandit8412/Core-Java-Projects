package loop;

public class ExceptionDemo {

	public static void main(String[] args) {
		try {
		int a=Integer.parseInt(args[0]);
		int b=Integer.parseInt(args[1]);
		int c=a/b;
		}
		catch(ArithmeticException e){
			System.out.println("Don't devide to zero");
		}
		catch(ArrayIndexOutOfBoundsException ae) {
			System.out.println("Plese pass two atlist value");
		}
		catch(NumberFormatException ne) {
			System.out.println("Don't pass Number value");
		}
        finally {
        	System.out.println("Hello finally");
        }
	}

}
