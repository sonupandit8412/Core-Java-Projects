package withoutThreadVariable;

import java.util.Scanner;

public class Substracting {

	public static void main(String[] args) {
		int a;
		int b;
		int sub;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Two Number");
		a=sc.nextInt();
		b=sc.nextInt();
		
		sub=a+(~b+1);
		System.out.println("a-b= "+sub);

	}

}
