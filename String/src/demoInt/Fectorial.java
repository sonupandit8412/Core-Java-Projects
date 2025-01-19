package demoInt;

import java.util.Scanner;

public class Fectorial {

	public static void main(String[] args) {
		int fact=1;
		int n;
		
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		
		for(int i=1; i<=n; i++) {
			fact=fact*i;
		}
       System.out.println("Fectorial of ["+n+"] is ->"+fact);
	}

}
