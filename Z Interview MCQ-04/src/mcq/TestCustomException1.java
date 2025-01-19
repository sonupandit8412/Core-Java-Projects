package mcq;

//class representing custom Exception
class InvalidAgeException extends Exception{
	public InvalidAgeException(String str) {
		//calling the cunstructor of parent Exception
		super(str);
	}
}
//class that used custom exception InvalidAgeException
public class TestCustomException1 {

	public static void validate(int age) throws InvalidAgeException {
		if(age<18) {
			//throw an object user define exception
			throw new InvalidAgeException("Age is not valid to vote");
		}
		else {
			System.out.println("You are eligible for vote");
		}
	}
	
	public static void main(String[] args) {
		try {
			validate(11);
		} catch (InvalidAgeException e) {
			System.out.println("Exception Catched...");
			// TODO Auto-generated catch block
			System.out.println("Exception Occured : "+e);
		}
		System.out.println("rest of the code.....");

	}

}
