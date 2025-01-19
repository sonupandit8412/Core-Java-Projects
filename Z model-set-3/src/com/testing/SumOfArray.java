package com.testing;

import java.util.ArrayList;
import java.util.List;

public class SumOfArray {

	public static void main(String[] args) {


		int[] array= {1,2,3,4,5};
		
		int sum=0;
		
		for(int i:array)
			sum+=i;
		
		System.out.println("Sum of array : "+sum);
		
		List<String> list1 = new ArrayList<>();
		list1.add("1");
		List<String> list2 = new ArrayList<>();
		list2.add("2");
		
		list1.addAll(list2);
		
		System.out.println(list1);
		
		String str1 = "abcdABCDabcdABCD";
		
		str1 = str1.replace("a", "").replace("B", " "); 

		System.out.println(str1);
	}

}
