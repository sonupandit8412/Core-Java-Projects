package set_4_string;

class MyCustomException extends Exception{
	public MyCustomException(String str) {
		super(str);
	}
}

public class SimpleCustomException {
	
	public static void valid(int age) throws MyCustomException {
		if(age<18) {
			throw new MyCustomException("Not valid for vote");
		}else {
			System.out.println("valid");
		}
	}

	public static void main(String[] args) {
		
		try {
			valid(5);
		} catch (MyCustomException e) {
			// TODO Auto-generated catch block
			System.out.println("Exception catched : "+e.getMessage());
		}
		System.out.println("Welcome");
		}       
	}