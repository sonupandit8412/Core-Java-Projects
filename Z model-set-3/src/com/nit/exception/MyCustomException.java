package com.nit.exception;

class InvalidAgeException extends Exception{

	private static final long serialVersionUID = 1L;
	
	public InvalidAgeException(String str) {
	
		super(str);
	}
	
}

public class MyCustomException {
	
	public static void validAge(int age) throws InvalidAgeException {
		
		if(age<18) {
			throw new InvalidAgeException("You are not eligible for vote becuse your age is "+age);
		}
		else {
			System.out.println("Welcome ");
		}
	
		
	}

	public static void main(String[] args){
		
              try {
				validAge(19);
			} catch (InvalidAgeException e) {
				System.out.println("Exception : "+e);
//				System.out.println("Message : "+e.getMessage());
			}
	}

}
