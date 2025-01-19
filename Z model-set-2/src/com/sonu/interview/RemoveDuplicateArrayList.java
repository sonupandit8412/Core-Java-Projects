package com.sonu.interview;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicateArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(12);
		list.add(20);
		list.add(100);
		list.add(10);
		list.add(30);
		list.add(5);
		list.add(10);
		list.add(20);
		
		System.out.println("Before : "+list);
		
		//In java8, we can used "distinct()" method for remove dublicate 
		List<Integer> removeDup=list.stream().distinct().toList();
		System.out.println("After  : "+removeDup);
		
	}
}
//Output:-
        //Before : [10, 12, 20, 100, 10, 30, 5, 10, 20]
        //After  : [10, 12, 20, 100, 30, 5]