package com.nit.array;
import java.util.Scanner;
public class SumOfArray {

	public static void main(String[] args) {
		int a[]=new int[5];
		int sum=0; int avg = 0;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the value of Arrays");
		for(int i=0; i<a.length; i++) {
			a[i]=s.nextInt();
		}
		System.out.println("Sum of arrays");
		for(int i=0; i<a.length; i++) {
			System.out.print(a[i]+" ");
			sum=a[i]+sum;
			 //avg=sum/5;
		}
		avg=sum/5;
	System.out.println("\n Addition of Array Element:"+sum);
	System.out.println("Average:"+avg);
	}

}
