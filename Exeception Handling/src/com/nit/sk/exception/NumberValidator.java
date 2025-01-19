package com.nit.sk.exception;

import java.util.*;
public class NumberValidator {
	static int validate(int num) throws IllegalArgumentException {
		if(num<=0)
			throw new IllegalArgumentException("Don't pass -ve number or zerro");
		int res=num+10;
		return res;
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		
		try {
			System.out.println("Enter number");
			int res=s.nextInt();
			validate(res);
			System.out.println("Result:"+res);
		}
		catch(InputMismatchException e) {
			System.out.println("Error:Enter only integer");
			s.nextLine();
		}
		catch(IllegalArgumentException e) {
			System.out.println("Error:"+e.getMessage());
		}
	}
 
}
