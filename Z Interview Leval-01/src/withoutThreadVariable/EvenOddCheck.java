package withoutThreadVariable;

import java.util.Scanner;

public class EvenOddCheck {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		
		switch(n%2) {
		case 0:
		System.out.println("Number is even");
		
		break;
		case 1:
		System.out.println("Number is odd");
	}
  }
}
