package withoutThreadVariable;

import java.util.Scanner;

public class Modulo {

	public static void main(String[] args) {
		int a;
		int b;
		int mod;
		int q;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Two Number");
		a=sc.nextInt();
		b=sc.nextInt();
		
		q=a/b;
		mod=a-b*q;
		
		System.out.println("Modulo Dividing is "+mod);

	}

}
