package com.nit.array;

public class LargestArrayVal {
	
	public static int getValue(int arr[],int totle) {
		
		for(int i=0; i<totle; i++) {
			for(int j=i+1; j<totle; j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		return arr[totle-2];
	}

	public static void main(String[] args) {

		int a[]= {10,50,20,71,82,45};
		
		System.out.println("First largest :"+getValue(a, a.length));
		
	}

}
