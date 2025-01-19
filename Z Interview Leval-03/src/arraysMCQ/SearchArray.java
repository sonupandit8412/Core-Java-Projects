package arraysMCQ;

import java.util.Scanner;

public class SearchArray {

	public static void main(String[] args) {
		int n;
		int count=0;
		int a[]= {10,20,10,40,50,20,40,70,80,90};
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		n=sc.nextInt();
		for(int i=0; i<a.length; i++) {
			if(a[i]==n) {
				count++;
			}
		}
			if(count>0)
				System.out.println(n+" is "+count+" times");
			else
				System.out.println("result not found");
	}
}
