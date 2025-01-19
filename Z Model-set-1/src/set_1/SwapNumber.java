package set_1;

import java.util.Scanner;

public class SwapNumber {

	public static void main(String[] args) {
		
		int x;
		int y;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter x");
		x=sc.nextInt();
		System.out.println("enter y");
		y=sc.nextInt();
		System.out.println("X "+x+" y "+y);
		x=x+y; 
		y=x-y;
		x=x-y; 
		
		System.out.println("X "+x+" y "+y);

	}

}
