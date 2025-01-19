package com.nit.sk.exception;

public class InnerDemo {

	public static void main(String[] args) {
		try{
			int a=Integer.parseInt(args[0]);
			System.out.println("a:"+a);

			try{
				int[] x=new int[a];
				System.out.println("array size:"+x.length);
			}
			catch(NullPointerException npe){
				System.out.println("NPE rised");
			}
			int b=a+20;
			System.out.println("b:"+b);
		}
		catch(ArrayIndexOutOfBoundsException aioobe){
			System.out.println("do not pass zerro");
		}
		catch(NumberFormatException nfe ){
			System.out.println("pass only int value");
		}
/*		catch(NegativeArraySizeException nas){
			int []x=new int[3];
			System.out.println("in outer try array size"+x.length);
		}
*/		System.out.println("after our try/ catch");

	}

}
