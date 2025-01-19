package com.nit.sk.exception;

public class InnerTryDemo {

	public static void main(String[] args) {
		try {
			System.out.println("in outer tery");//1
			
			try {
				System.out.println("in inner try");//2
				System.out.println(10/0);
			}
			catch(ArithmeticException nas) {
				System.out.println("in inner catch");//3
			}
			System.out.println("After / inner try and catch");//4
		}// outer try end
		catch(ArithmeticException nas) {
			System.out.println("in outer catch");
		}
		System.out.println("After our try/catch");//5

	}

}
