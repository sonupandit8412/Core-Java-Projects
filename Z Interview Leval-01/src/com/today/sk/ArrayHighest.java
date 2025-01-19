package com.today.sk;

public class ArrayHighest {
	static int arr[]= {70,60,80};
	
	static int highest() {
		int i;
		int max=arr[0];
		
		for(i=1; i<arr.length; i++) {
			if(arr[i]>max) 
				max=arr[i];
			
		}
		return max;
	}

	public static void main(String[] args) {
		System.out.println("Highest in given array is -> "+highest());
	}

}
