package com.nit.sk.exception;
import java.util.InputMismatchException;
import java.util.Scanner;
public class test05 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		 int a = 0;
		 while(true) {
			 try {
				 System.out.println("Enter Fnumber");
				 a=s.nextInt();
				 break;
			 }
			 catch(InputMismatchException e) {
				 System.out.println("plese inter only integer");
				 s.nextLine();
			 }
			 while(true) {
				 try {
				 System.out.println("Enter sno");
				 int b=s.nextInt();
				 int c=a/b;
				 System.out.println("Result:"+c);
				 break;
			 }
			 catch(InputMismatchException e) {
				 System.out.println("plese enter only integer \n");
				 s.nextLine();
			 }
				 catch(ArithmeticException e) {
					 System.out.println("plese don't Enter zerro \n");
	         }
		   }
		}
	}
}
