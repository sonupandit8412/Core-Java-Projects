package set_1;

import java.util.Scanner;

public class LeapYears {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter years");
		int n=sc.nextInt();
		
		if(n%4==0) {
			System.out.println(n+ " is leap years");
		}  
		else if(n%100==0) {
			System.out.println(n+" is not leap year");
		}
		else if(n%400==0) {
			System.out.println(n+ " is leap years");
		}
		else
			System.out.println("it is not leap years");
	}

}
