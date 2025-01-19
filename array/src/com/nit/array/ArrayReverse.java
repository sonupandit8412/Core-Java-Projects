package com.nit.array;
import java.util.Scanner;
public class ArrayReverse {

	public static void main(String[] args) {
		int a[]=new int[5];
		Scanner s=new Scanner(System.in);
		System.out.println("Enter element in array");
		for(int i=0; i<a.length; i++) {
			a[i]=s.nextInt();
		}
		System.out.println("Array elements");
		for(int i=0; i<a.length; i++) {
			System.out.println("Value of arrays "+i+"is :"+a[i]);
		}
		System.out.println("Array element in reverse");
		for(int i=a.length-1; i>=0; i-- ) {
			System.out.println("Value of arrays "+i+"is :"+a[i]);
		}

	}

}
