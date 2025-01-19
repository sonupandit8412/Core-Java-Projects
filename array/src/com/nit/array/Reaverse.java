package com.nit.array;
import java.util.Scanner;
public class Reaverse {

	public static void main(String[] args) {
		int[]a=new int[5];
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the array value");
		for(int i=0; i<5; i++) {
			a[i]=s.nextInt();
		}
		System.out.println("reverse output");
		for(int i=a.length-1; i>=0; i--) {
			System.out.print(a[i]+" ");
		}
		System.out.print(" ");
	}
}
