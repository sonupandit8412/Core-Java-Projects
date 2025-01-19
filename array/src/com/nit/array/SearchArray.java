package com.nit.array;
import java.util.Scanner;
public class SearchArray {
	public static void main(String[] args) 
	{
		
		int n;
		int[] a=new int[5];
		int count = 0;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the array");
		for(int i=0; i<a.length; i++){
			a[i]=s.nextInt();

	}
		System.out.println("Array Elements");
	    for(int i=0; i<a.length; i++){
	        System.out.print(a[i]+" ");
	}
	    System.out.println("Array Elements");
	    for(int i=0; i<a.length; i++){
	        System.out.println("value of  ["+i+"]  is " +a[i]);
		}
		System.out.println("\n Enter the search element");
		 n=s.nextInt();
		for(int i=0; i<a.length; i++){
			if(a[i]==n){
				count++;
			}
			//System.out.println(a[i]);
		}
		if(count<0){
			System.out.print("iteam found"+count+"times");
		}
		else{
			System.out.print("iteam not found");
		}
  }
}