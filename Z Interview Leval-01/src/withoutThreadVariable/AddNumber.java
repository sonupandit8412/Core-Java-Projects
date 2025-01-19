package withoutThreadVariable;

import java.util.Scanner;

public class AddNumber {

	public static void main(String[] args) {
		int num1;
		int num2;
		int add;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the two value ");
		num1=sc.nextInt();
		num2=sc.nextInt();
		add=num1-(-num2);
		
		System.out.println("Add of num1+num2=> "+add);

	}

}
