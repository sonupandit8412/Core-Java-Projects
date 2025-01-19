package withoutThreadVariable;

import java.util.Scanner;

public class ArrayOrder {

	public static void main(String[] args) {
		int[] a=new int[5];
		int temp;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Element in Array");
		
		for(int i=0; i<a.length; i++) {
			a[i]=sc.nextInt();		
	}
	for(int i=0; i<a.length; i++ ) {
		for(int j = 0; j<a.length; j++) {
			if(a[i]>a[j]) {
				temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
	}//end loop
	System.out.println("Accending Order Array");
	for(int i=0; i<a.length; i++) {
		System.out.print(a[i]+" ");
	}
	for(int i=0; i<a.length; i++ ) {
		for(int j = 0; j<a.length; j++) {
			if(a[i]<a[j]) {
				temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
	}//end loop
	System.out.println("\nDeccending Order Array");
	for(int i=0; i<a.length; i++) {
		System.out.print(a[i]+" ");
	}
  }
}























