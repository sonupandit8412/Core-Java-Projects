package demoInt;

import java.util.Scanner;

public class AddEven {

	public static void main(String[] args) {
		int add=0;
		int n;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value");
		n=sc.nextInt();
		
		for(int i=0; i<=n; i++) {
			if(i%2==0) {
				add=add+i;
			}
		}
        System.out.println("Add of ["+n+"] even number is -> "+add);
	}
}




