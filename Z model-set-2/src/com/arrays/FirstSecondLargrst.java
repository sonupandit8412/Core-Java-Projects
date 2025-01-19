package com.arrays;

public class FirstSecondLargrst {
	
	public static int largValue(int arr[],int totle) {
		
		for(int i=0; i<totle; i++) {
			for(int j=i+1; j<totle; j++) {
				if(arr[i]>arr[j]){
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		return arr[totle-1];
	}


	public static void main(String[] args) {
		int a[]= {4,6,8,9,3};
		int b[]= {10,50,40,30,90};
		
		System.out.println(largValue(a,a.length));
		System.out.println(largValue(b,b.length));
	}
}
