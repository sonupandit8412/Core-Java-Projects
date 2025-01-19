package com.testing;

import java.util.Arrays;

public class SortArray {

	public static void main(String[] args) {

		int []arry= {1,2,3,-1,-2,4};
		
		Arrays.sort(arry);
		System.out.println(Arrays.toString(arry));
		
		
		Integer []a1= {1,2,3,2,1};
		Integer []a2= {1,2,3};
		Integer []a3= {1,2,3,4};
		
		boolean b=Arrays.equals(a1, a3);
		
		System.out.println(a1.equals(a2));
		System.out.println(b);
	}

}
