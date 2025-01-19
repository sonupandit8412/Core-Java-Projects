package com.nit.logical;

import java.util.Scanner;

public class AgeCalcluteWithoutPredefine {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Emter Date");
		int d=sc.nextInt();
		
		System.out.println("Enter Month");
		int m=sc.nextInt();
		
		System.out.println("Enter yer");
		int y=sc.nextInt();
		
		if(m==2) {

			int d1=28-(28-d);
			int m1=4-m;
			int y1=2023-y;
			
			System.out.println(y1+" years "+m1+" month "+d1+" day");
	    }
		else if(m==4 || m==6 || m==9 || m==11) {

			int d1=30-(30+27-d);
			int m1=4-m;
			int y1=2023-y;
			
			System.out.println(y1+" years "+m1+" month "+(-1*d1)+" day");
	    }
		else {

			if(m<=12 && d<=31 &&  y<=2023) {
				int d1=30-(30+27-d);
				int m1=4-m;
				int y1=2023-y;
				System.out.println(y1+" years "+m1+" month "+(-1*d1)+" day");

				}else {
					System.out.println("Not valid");
				}
	    }
	}
}
