package com.nit.array;

public class MissingNumberArray {

	public static void main(String[] args) {
		
		int arr[]= {2,1,5,4,7,5,4,9,9};
		int []register=new int[10];
		
		for(int i:arr) {
			register[i]=1;
		}
		
		System.out.println("Missing Number");
		
		for(int i=1; i<register.length; i++) {
			if(register[i]==0) {
				System.out.println(i);
			}
		}
	}
}
