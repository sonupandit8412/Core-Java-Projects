package set_1;

import java.util.Scanner;

public class SumAny {

	public static void main(String[] args) {
		int sum=0;
		int even=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		
		for(int i=1; i<=n; i++) {
			sum=sum+i;
			if(i%2==0) {
				even=even+i;
			}
		}  
        System.out.println("sum of "+n+" is -> "+sum);
        System.out.println("even sum "+even);
	}
}