package ArrayMCQ;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayEqual {

	public static void main(String[] args) {
		int a1[]=new int[5];
		int a2[]=new int[5];
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Data in array a1");
		for(int i=0; i<a1.length; i++) {
			a1[i]=sc.nextInt();
		}
		
		System.out.println("Enter Data in array a2");
		for(int i=0; i<a2.length; i++) {
			a2[i]=sc.nextInt();
		}
        
		for(int i=0; i<a1.length; i++) {
			System.out.print(a1[i]+" ");
		}
		System.out.println();
		for(int i=0; i<a2.length; i++) {
			System.out.print(a2[i]+" ");
		}
		System.out.println();
		boolean b=Arrays.equals(a1, a2);
		System.out.println("a1==a2 --> "+b);
	}
}
