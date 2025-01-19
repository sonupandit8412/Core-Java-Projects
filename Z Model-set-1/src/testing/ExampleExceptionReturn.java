package testing;

public class ExampleExceptionReturn {

	public static int m1() {
		try {
			System.out.println("Outer try");
			try {
				System.out.println("Inner try");
				//System.out.println(10/0);
			}catch (NullPointerException e) {
				System.out.println("in inner catch");
			}
			finally {
				System.out.println("In inner finally");
				//return 20;
			}
			//System.out.println("After innre try/catch");
		} 
		catch (NullPointerException e) {
			System.out.println("Outer catch");
			
		}
		finally {
			System.out.println("In outer finally");
			
		}
		System.out.println("After/outer/try /catch/finally");
		return 30;
	}
	
	public static void main(String[] args) {
		System.out.println(m1());
      
	}
   
}
