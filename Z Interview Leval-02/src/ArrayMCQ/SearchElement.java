package ArrayMCQ;

import java.util.Scanner;

public class SearchElement {

	public static void main(String[] args) {
		int n, count=0;
		int a[]= {10,20,30,30,40,50,60};
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the search value");
		n=sc.nextInt();
		for(int i=0; i<a.length; i++) {
			if(a[i]==n) {
				count++;
			}
		}
        if(count>0) {
        	System.out.println("Iteam found "+count+" times");
        }
        else {
        	System.out.println("iteam not found");
        }
	}
}
