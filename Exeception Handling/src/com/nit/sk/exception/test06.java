package com.nit.sk.exception;

public class test06 {
	public static void main(String[] args) 
	{
	try{  
		System.out.println("in try block");
		int a=Integer.parseInt(args[0]);
		int b=Integer.parseInt(args[1]);
        int c=a/b;
		System.out.println(c);
			try{
				System.out.println("in inner try block");
				System.out.println(10/0);
			}
			catch(NumberFormatException nfe){
				System.out.println("plese pass only integer value");
			}
			catch(ArrayIndexOutOfBoundsException aioobe){
				System.out.println("plese pass atlist two integer value");
			}
			catch(NullPointerException npe){
				System.out.println("plese don't pass null value");
			}
			finally{
				System.out.println("inner of finally block");
			}
			System.out.println("inner of try/catch/finally");
		}
		catch(NegativeArraySizeException nrse){
			System.out.println("plese don;t pass negative value");
		}
		catch(ArithmeticException ae){
			System.out.println("outer catch block");
		}
		finally{
			System.out.println("outer finally block");
		}
		System.out.println("outer of try/catch/finally");
	}

}
