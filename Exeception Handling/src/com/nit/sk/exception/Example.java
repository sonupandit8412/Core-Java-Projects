package com.nit.sk.exception;

public class Example {
 
	void m1() {
		System.out.println("1");
		try {
			System.out.println("2");
			System.out.println("3");
			System.out.println("4");		
	}
	catch(ArrayStoreException e) {
	System.out.println("5");
	System.out.println("6");
	System.out.println("7");
	}
}
	public static void main(String[] args) {
	 Example e1=new Example();
	 e1.m1();
	}

}
