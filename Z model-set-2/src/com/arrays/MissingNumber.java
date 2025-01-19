package com.arrays;

public class MissingNumber {

	public static void main(String[] args) {
		int []a= {1,1,2,3,5,5,7,9,9,9};
		
		int []register=new int[10];
		
		for(int i1:a) {
			register[i1]=1;
			System.out.println(i1);
		}
		
		System.out.println("Missing Number");
        for(int i=1; i<a.length; i++) {
        	if(register[i]==0) {     //remove duplicate==1
        		System.out.println(i);
        	}
        }
	}
}


