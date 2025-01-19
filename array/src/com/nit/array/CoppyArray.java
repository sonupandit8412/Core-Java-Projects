package com.nit.array;
import java.util.Scanner;
public class CoppyArray {

	public static void main(String[] args) {
		int a[]=new int [5];
		int b[]=new int [5];
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter value in first arrays");
		for(int i=0; i<a.length; i++) {
			a[i]=s.nextInt();
		}
        System.out.println("Enter the value in firat Arrays");
        for(int i=0; i<a.length; i++) {
        	System.out.print(a[i]+" ");
        }
        System.out.println("\n"+"Coppy arrays");
        for(int i=0; i<b.length; i++) {
        	b[i]=a[i];
        	System.out.print(b[i]+" ");
        }
	}

}
