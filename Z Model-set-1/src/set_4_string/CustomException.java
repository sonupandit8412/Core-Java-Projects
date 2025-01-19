package set_4_string;

class InvalidAgeException extends Exception{
	public InvalidAgeException(String str) {
		super(str);
	}
}

//the class used custom exception InvalidAgeException
public class CustomException {
        public static void validate(int age) throws InvalidAgeException {
        	if(age<18) {
        		throw new InvalidAgeException("Age is not valid to vote");
        	}else {
				System.out.println("you are eligible for vote");
			}
        }
        
        public static void main(String[] args) {
			try {
				validate(19);
			}catch (InvalidAgeException e) {
				System.out.println("Exception catched...");
			    System.out.println("Exception occurd : "+e);
			}
			System.out.println("rest of the code.....");
		}
}
