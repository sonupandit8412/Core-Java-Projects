package com.nit.sk.exception;

public class NewDemo {

	public static void main(String[] args) {
		try {
			System.out.println("in try");
			System.out.println(10/0);
			
		}
		catch(NullPointerException ae ) {
			System.out.println("in catch");
		}
		finally {
			System.out.println("in finally");
		}
		System.out.println("After try/catch/finally");
	}

}
