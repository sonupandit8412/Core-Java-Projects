package com.nit.sk.exception;

public class Division1 {
	public static void main(String[] args) {
		try {
			int a=Integer.parseInt(args[0]);
			int b=Integer.parseInt(args[1]);
			
			int c=a/b;
			System.out.println(c);
		}
   catch(ArrayIndexOutOfBoundsException aiob) {
	   System.out.println("plese pass the atlist two integer value");
      }
   catch(NumberFormatException nfe) {
	   System.out.println("plese pass only integer value");
   }
		catch(ArithmeticException ae) {
			System.out.println("plese DONOT pass second value as zero");
		}
	}
}
