package withoutThreadVariable;

import java.util.Scanner;

public class SwapNumber {

	public static void main(String[] args) {
		int a;
		int b;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Value of a: ");
		a=sc.nextInt();
		System.out.print("Enter the value of b: ");
		b=sc.nextInt();
		
		System.out.println("\nBefore swap  a: "+a+" b: "+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After swap   a: "+a+" b: "+b);
	}

}
