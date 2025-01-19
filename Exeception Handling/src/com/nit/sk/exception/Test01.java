package com.nit.sk.exception;

public class Test01 {
	public static void main(String[]args)
	{
	     try{
			 System.out.println("in try block");
			int a=Integer.parseInt(args[0]);
			int b=Integer.parseInt(args[1]);
	        int c=a/b;
			System.out.println(c);
		   }
	       catch(ArrayIndexOutOfBoundsException aoobe){
	    	   System.out.println("plese pass alternate two integer value");
	       }
		   catch(NullPointerException npe){
			System.out.println("only pass one int value");
		   }
		   catch(ArithmeticException ae){
			System.out.println("don't pass int/zerro");
		   }
		   catch(NumberFormatException nfe){
			System.out.println("don't pass Alpha numeric value");
		   }
	//	   catch(Exception e){
	//		System.out.println("value of c:");
	//	   }
		   finally{
			System.out.println("in finally block");
		   }
		   System.out.println("out of try/catch/finally");

		}
}
