package mcq;

class InvalidAgeExe extends Exception{
	public InvalidAgeExe(String str) {
		super(str);
	}
}

public class DemoCustomException {
	
	public static void valid(int age) throws InvalidAgeExe {
		if(age<18) {
			throw new InvalidAgeExe("Not eligible for vote..!");
		}
		else {
			System.out.println("Welcome in vote...");
		}
	}	
	public static void main(String[] args) {
		try {
			valid(16);
		} catch (InvalidAgeExe e) {
			System.out.println("Catched User Exception ");
			System.out.println("Exception Occured : "+e);
		}
        System.out.println("code is rest....");
	}
}
