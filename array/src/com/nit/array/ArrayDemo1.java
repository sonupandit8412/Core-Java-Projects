package com.nit.array;
import java.util.Scanner;
public class ArrayDemo1 {

	public static void main(String[] args) {
		int arr[]=new int[5];
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Element of the array:");
		for(int i=0; i<5; i++) {
			System.out.println("Enter the value of array["+i+"]:");
			arr[i]=s.nextInt();
		}
		System.out.println("Contant of array:");
		
		for(int i=0; i<5; i++) {
			System.out.println("Value at Array["+i+"]is"+arr[i]);
		}
	}

}
