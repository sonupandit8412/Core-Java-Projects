package com.exception;

class InvalidAgeException extends Exception{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidAgeException(String str) {
		super(str);
	}
}


public class CustomException {
	
	public static void validate(int age) throws InvalidAgeException {
		if(age<18) {
			throw new InvalidAgeException("Age is not valid for vote");
		}
		else {
			System.out.println("You are eligible for vote");
		}
	}
    
	public static void main(String[] args) {
		
        try {
			validate(1);
		} catch (InvalidAgeException e) {
			System.out.println("Exception catched.....!");
			System.out.println("Exception occured "+e);
		}
	}

}
