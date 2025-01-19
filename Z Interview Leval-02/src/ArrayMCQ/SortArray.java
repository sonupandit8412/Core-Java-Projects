package ArrayMCQ;

import java.util.Arrays;
import java.util.Scanner;

public class SortArray {

	public static void main(String[] args) {
		int a[]=new int[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Data In the Array");
		
		for(int i=0; i<a.length; i++) {
			a[i]=sc.nextInt();
		}
        Arrays.sort(a);
        for(int i=0; i<a.length; i++) {
        	System.out.print(a[i]+" ");
        }
        System.out.println();
        //===================================================
        int b[]=new int[] {40,50,10,47,60};
        Arrays.sort(b);
        
        for(int i=0; i<b.length; i++) {
        	System.out.print(b[i]+" ");
        }
	}
}









