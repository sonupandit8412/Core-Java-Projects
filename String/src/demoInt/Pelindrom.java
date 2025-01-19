package demoInt;

import java.util.Scanner;

public class Pelindrom {

	public static void main(String[] args) {
		String a,b;
		StringBuffer sb;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string value");
		a=sc.nextLine();
		sb=new StringBuffer(a);
		b=sb.reverse().toString(); 
		
		if(a.equals(b)) {
			System.out.println("Entired String is pelindrom");
		}
		else {
			System.out.println("Entired String is not pelindrom");
		}

	}

}
