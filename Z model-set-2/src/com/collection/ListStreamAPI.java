package com.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ListStreamAPI {

	public static void main(String[] args) {

		List<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(50);
		list.add(20);
		list.add(5);
		list.add(10);
		list.add(0);
		
		System.out.println(list);
		//Sorted collection
		List<Integer> l1=list.stream().sorted().toList();
		System.out.println("Sorted : "+l1);
		
		//Reverse Sorted
		List<Integer> l2=list.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println("Reverse sort : "+l2);
		
		
		
		//Remove Duplicate
		List<Integer> l3=list.stream().distinct().toList();
		System.out.println("Remove Duplicate : "+l3);
		
		//first and second largest value
		List<Integer> l4=list.stream().sorted().distinct().toList();
		System.out.println("first larg : "+l4.get(l4.size()-1));
		System.out.println("second larg : "+l4.get(l4.size()-2));
		
		//reverse list
		Collections.reverse(list);
		System.out.println("reverse list : "+list);
		
		//addition
		Optional<Integer> l5=list.stream().reduce(Integer::sum);
		System.out.println("Sum of the list : "+l5.get());
		
		//factorial of list
		List<Integer> l6=list.stream().map(i->i*i).toList();
		System.out.println("Factorial  "+l6);
		
		//CompareTo
		Integer min=list.stream().min((x,y)->x.compareTo(y)).get();
		System.out.println("Minimum : "+min);
		
		//max
		Integer max=list.stream().max((x,y)->x.compareTo(y)).get();
		System.out.println("Maximum : "+max);
		
		//filter
		List<Integer> fil=list.stream().filter(i->i%2==0).toList();
		System.out.println("filter%2 : "+fil);
		
		//Contains
		System.out.println("contains 90 : "+list.contains(90));
		System.out.println("contains 10 : "+list.contains(10));
		
		//sum
		Integer reduceSum=list.stream().reduce(0, (a,b)->a+b);
		System.out.println("Sum : "+reduceSum);
		
		//multiplication
		List<Integer> n1=Arrays.asList(1,5,7,4,3,1);
		Integer reduceMul=n1.stream().reduce(1,(a,b)->a*b);
		System.out.println("reduce mul : "+reduceMul);
		
		//limit
		list.stream().limit(2).forEach(System.out::println);
		System.out.println();
		list.stream().skip(3).forEach(System.out::println);
	}
}

